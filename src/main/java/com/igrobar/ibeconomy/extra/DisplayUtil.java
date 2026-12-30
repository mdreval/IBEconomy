package com.igrobar.ibeconomy.extra;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.bukkit.entity.Display;

/**
 * Масштаб, сдвиг и поворот сущностей-дисплеев (TextDisplay, ItemDisplay) через Transformation.
 * Классы JOML есть на любом сервере 1.19.4+, поэтому вызываются через рефлексию: плагин не тянет их с собой.
 * Scale, offset and rotation of display entities through Transformation. JOML is on every 1.19.4+ server,
 * so it is called reflectively and the plugin does not bundle it.
 */
final class DisplayUtil {
    private static volatile boolean ready;
    private static Constructor<?> vector;
    private static Constructor<?> axisAngle;
    private static Constructor<?> transformation;
    private static Method setTransformation;

    private DisplayUtil() {
    }

    private static boolean init() {
        if (ready) {
            return vector != null;
        }
        synchronized (DisplayUtil.class) {
            if (!ready) {
                try {
                    ClassLoader loader = Display.class.getClassLoader();
                    Class<?> vectorType = Class.forName("org.joml.Vector3f", true, loader);
                    Class<?> angleType = Class.forName("org.joml.AxisAngle4f", true, loader);
                    Class<?> transformationType = Class.forName("org.bukkit.util.Transformation", true, loader);
                    vector = vectorType.getConstructor(float.class, float.class, float.class);
                    axisAngle = angleType.getConstructor(float.class, float.class, float.class, float.class);
                    transformation = transformationType.getConstructor(vectorType, angleType, vectorType, angleType);
                    setTransformation = Display.class.getMethod("setTransformation", transformationType);
                } catch (ReflectiveOperationException | LinkageError exception) {
                    vector = null;
                }
                ready = true;
            }
        }
        return vector != null;
    }

    /**
     * Сдвиг по высоте, поворот вокруг вертикальной оси (радианы) и масштаб.
     * Height offset, rotation around the vertical axis (radians) and scale.
     */
    static void transform(Display display, float offsetY, float angleY, float scale) {
        if (!init()) {
            return;
        }
        try {
            Object translation = vector.newInstance(0f, offsetY, 0f);
            Object left = axisAngle.newInstance(angleY, 0f, 1f, 0f);
            Object size = vector.newInstance(scale, scale, scale);
            Object right = axisAngle.newInstance(0f, 0f, 1f, 0f);
            setTransformation.invoke(display, transformation.newInstance(translation, left, size, right));
        } catch (ReflectiveOperationException | RuntimeException exception) {
            // старое ядро без поддержки — без масштаба / an old core — no scaling
        }
    }

    /**
     * Сдвиг по высоте и масштаб с отдельной высотой (полоса фона ниже обычной строки).
     * Height offset and a scale with its own height (a background strip lower than a normal line).
     */
    static void transformY(Display display, float offsetY, float scale, float scaleY) {
        transformY(display, offsetY, 0f, scale, scaleY);
    }

    /** Ещё и со сдвигом вглубь: минус — дальше от того, кто смотрит. / Also moved in depth: a minus is farther from the one who looks. */
    static void transformY(Display display, float offsetY, float offsetZ, float scale, float scaleY) {
        if (!init()) {
            return;
        }
        try {
            Object translation = vector.newInstance(0f, offsetY, offsetZ);
            Object none = axisAngle.newInstance(0f, 0f, 1f, 0f);
            Object size = vector.newInstance(scale, scaleY, scale);
            setTransformation.invoke(display, transformation.newInstance(translation, none, size, axisAngle.newInstance(0f, 0f, 1f, 0f)));
        } catch (ReflectiveOperationException | RuntimeException exception) {
            // старое ядро / an old core
        }
    }
}
