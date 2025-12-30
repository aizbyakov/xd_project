package com.andrei.izbiakov.prj.xd.engine;

public class Engine {
    private final EngineCallback callback;
    private Thread thread;

    public Engine(EngineCallback callback) {
        if (callback == null)
            throw new IllegalArgumentException("callback is NULL");

        this.callback = callback;
    }

    public final void start() {
        if (thread == null)
            thread = new EngineThread();

        thread.start();

        System.out.println("Engine thread has been started");
    }

    public final void stop() {
        if (thread != null)
            thread.interrupt();

        thread = null;

        System.out.println("Engine thread has been stopped");
    }

    private class EngineThread extends Thread {

        EngineThread() {
            super();

            setName(getClass().getName());
        }

        @Override
        public void run() {
            double NANO_TICKS_IN_SECOND = 1_000_000_000.0;
            int MODEL_UPDATES_IN_SECOND = 60;
            double jvmTickTime = NANO_TICKS_IN_SECOND / MODEL_UPDATES_IN_SECOND;
            double delta = 0;

            int updatesCountCur = 0;
            int framesCountCur = 0;

            long jvmLastTime = System.nanoTime();
            long timer = System.currentTimeMillis();

            try {
                while (!interrupted()) {
                    long jvmNow = System.nanoTime();
                    delta += (jvmNow - jvmLastTime);
                    jvmLastTime = jvmNow;

                    while (delta >= jvmTickTime) {
                        callback.onUpdate();
                        updatesCountCur++;
                        delta -= jvmTickTime;
                    }

                    callback.onRender();

                    framesCountCur++;

                    double FRAME_RATE_COUNTS_UPDATE_EVERY_MILLS = 1000;
                    if (System.currentTimeMillis() - timer > FRAME_RATE_COUNTS_UPDATE_EVERY_MILLS) {
                        timer += FRAME_RATE_COUNTS_UPDATE_EVERY_MILLS;

                        callback.setUpdateCounter(updatesCountCur);
                        callback.setFramesCounter(framesCountCur);

                        updatesCountCur = 0;
                        framesCountCur = 0;
                    }

                    Thread.sleep(5);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
