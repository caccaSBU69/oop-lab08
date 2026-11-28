package it.unibo.mvc;

import it.unibo.mvc.api.DrawNumberController;
import it.unibo.mvc.api.DrawNumberView;
import it.unibo.mvc.controller.DrawNumberControllerImpl;
import it.unibo.mvc.model.DrawNumberImpl;

import java.lang.reflect.InvocationTargetException;

/**
 * Application entry-point.
 */
public final class LaunchApp {

    private static final int VIEWS = 3;

    private LaunchApp() { }

    /**
     * Runs the application.
     *
     * @throws ClassNotFoundException if the fetches class does not exist
     * @throws NoSuchMethodException if the 0-ary constructor do not exist
     * @throws InvocationTargetException if the constructor throws exceptions
     * @throws InstantiationException if the constructor throws exceptions
     * @throws IllegalAccessException in case of reflection issues
     * @throws IllegalArgumentException in case of reflection issues
     */
    public static void main() throws ClassNotFoundException, NoSuchMethodException,
            InvocationTargetException, InstantiationException, IllegalAccessException {
        final var model = new DrawNumberImpl();
        final DrawNumberController app = new DrawNumberControllerImpl(model);

        final var swingConstructor = Class.forName("it.unibo.mvc.view.DrawNumberSwingView")
                .asSubclass(DrawNumberView.class)
                .getConstructor();
        final var consoleConstructor = Class.forName("it.unibo.mvc.view.DrawNumberStandardOutputView")
                .asSubclass(DrawNumberView.class)
                .getConstructor();

        for (int i = 0; i < VIEWS; i++) {
            app.addView(swingConstructor.newInstance());
            app.addView(consoleConstructor.newInstance());
        }
    }
}
