package org.example.burda;

public abstract class Handler {
    private Handler processor;
    public static final int QUIT = 10;
    public static final int JACKPOT = 1;
    public static final int WIN     = 2;
    public static final int LOSS    = 3;
    public static final int REFUND  = 4;

    Handler(Handler processor){
        this.processor = processor;
    }

    public int process(int request){
        if (processor != null) return processor.process(request);
        else return 0;
    }
}
