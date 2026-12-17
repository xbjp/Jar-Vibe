package com.jarvibe.util;

import org.lwjgl.glfw.GLFW;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public class ClickCounter {
    private static final Deque<Long> left = new ArrayDeque<>();
    private static final Deque<Long> right = new ArrayDeque<>();
    private static boolean lastLeft = false;
    private static boolean lastRight = false;

    public static void update(long window) {
        long now = System.currentTimeMillis();
        boolean leftDown = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        boolean rightDown = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
        if (leftDown && !lastLeft) {
            left.addLast(now);
        }
        if (rightDown && !lastRight) {
            right.addLast(now);
        }
        lastLeft = leftDown;
        lastRight = rightDown;
        trim(left, now);
        trim(right, now);
    }

    private static void trim(Deque<Long> clicks, long now) {
        Iterator<Long> it = clicks.iterator();
        while (it.hasNext() && now - it.next() > 1000L) {
            it.remove();
        }
    }

    public static int getLeft() {
        return left.size();
    }

    public static int getRight() {
        return right.size();
    }
}
