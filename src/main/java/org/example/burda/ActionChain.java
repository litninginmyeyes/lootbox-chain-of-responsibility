package org.example.burda;

import java.util.Random;

public class ActionChain {
    Handler chain;
    Random random;

    ActionChain(){
        random = new Random();
        buildChain();
    }

    public int spin(){
        return chain.process(random.nextInt(4)+1);
    }

    private void buildChain(){
        chain = new JackpotHandler(new WinHandler(new RefundHandler(new LossHandler(null))));
    }
}
