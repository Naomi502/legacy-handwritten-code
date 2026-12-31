import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class ShopFrame extends JFrame {

    public static void showShopFrame(){
        ShopFrame shopFrame = new ShopFrame("线条小狗商店");
        shopFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        shopFrame.setSize(700, 500);
        shopFrame.setLocationRelativeTo(null);
        shopFrame.setVisible(true);
    }
    public ShopFrame(String title){
        super(title); // 调用超类构造方法设置窗口标题
    }
}