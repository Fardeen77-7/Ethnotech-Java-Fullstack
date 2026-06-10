package LearningThreads.Threads.Basics;

public class MyThreads extends Thread{
      public void run()
        {
            for(int i=1;i<=3;i++) {
                try {
                    Thread.sleep(2000);
                    System.out.println(i + "I am Join");
                } catch (InterruptedException e)
                {
                    throw new RuntimeException(e);
            }
        }
    }

}