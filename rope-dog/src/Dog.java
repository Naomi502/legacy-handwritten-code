import java.util.Timer;
import java.util.TimerTask;

public class Dog implements AnimalRule {

    private final String name;
    int sleepCount;

    int happyValue;
    int hungerValue; // 添加hunger变量
    int happyAdd;
    int hungerAdd;

    public Dog(String name) {
        this.name = name;
        this.hungerValue = 100;
        this.happyValue = 100;
        this.happyAdd = 10;
        this.hungerAdd = 10;
    }

    public void HungerTimer() {
        Timer timer = new Timer();
        // 每隔一秒检查一次饱食度并减少
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                if (hungerValue > 0) { // 确保hunger不会变成负数
                    hungerValue = hungerValue - hungerAdd;
                    System.out.println("小狗" + name + "的饥饿度减少了，当前饱食度为：" + hungerValue);
                    //实现弹窗
                    System.out.println("当前饱食度: " + hungerValue);
                }else{
                    System.out.println("小狗" + name + "饿死了");
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.exit(-1);
                }
            }
        }, 0, 10000);
    }

    //systemout为待实现功能
    public void makeSleep() {
        sleepCount += 1;
        System.out.println("小狗" + name + "正在睡觉");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("小狗" + name + "睡了" + sleepCount + "次");
    }

    public void makeEat() {
        hungerValue += happyAdd;
        System.out.println("小狗" + name + "正在吃饭");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if (hungerValue > 100){
            System.out.println("小狗当前已经吃饱了，当前饱食度：" + hungerValue);
            hungerValue = 100;
        } else if (hungerValue < 100){
            System.out.println("小狗当前饱食度：" + hungerValue);
        }
        MySQLRule.updatedoghunger(hungerValue);
    }

    public void makeNoise() {
        System.out.println("小狗" + name + "正在叫");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("小狗的开心值增加" + happyAdd);
    }

    public void makeMove() {
        //暂未实现
        System.out.println("小狗" + name + "正在走");
    }
}

//    public void reduceHunger() {
//        if (hungerValue > 0) { // 确保hunger不会变成负数
//            hungerValue = hungerValue - hungerAdd;
//            System.out.println("小狗" + name + "的饥饿度减少了，当前饱食度为：" + hungerValue);
//            //实现弹窗
//        }
//    }
