import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Objects;
import javax.swing.*;

public class DogFrame extends JFrame {


    private static Point initialClick;

    public void exitapp() {
        System.exit(0);
    }
    // 新增静态方法，用于在外部调用以显示框架
    public static void showDogFrame() {
        Dog amy = new Dog("amy");//初始化线条小狗
        amy.HungerTimer();//开始 HungerTimer


        ImageIcon amydog = new ImageIcon(Objects.requireNonNull(DogFrame.class.getResource("/amy/amydog.gif")));
        JLabel label = new JLabel(amydog);
        label.setBounds(0, 0, 140, 140);

        DogFrame amyFrame = new DogFrame("RopeDog v0.1 Test"); //构造方法
        // 获取屏幕尺寸
        Dimension screenSize = java.awt.Toolkit.getDefaultToolkit().getScreenSize();

        // 设置JFrame的大小，这里假设你想要的窗口宽度为300，高度为200
        int frameWidth = 140;
        int frameHeight = 140;

        // 计算窗口出现在右下角并稍微移动出来的起始位置
        // 这里我们让窗口从右下角向内移动10像素，以达到“移动出来”的效果
        int xPosition = (int) screenSize.getWidth() - frameWidth - 20;
        int yPosition = (int) screenSize.getHeight() - frameHeight - 30;
        amyFrame.setLocation(xPosition, yPosition);

        amyFrame.setUndecorated(true);
        amyFrame.setBackground(new Color(0, 0, 0, 0));
        amyFrame.getContentPane().add(label);
        amyFrame.setSize(frameWidth, frameHeight);
        amyFrame.setAlwaysOnTop(true);

        amyFrame.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                initialClick = e.getPoint(); // 记录点击位置
            }
        });

        amyFrame.addMouseMotionListener(new MouseAdapter() {
            public void mouseDragged(MouseEvent e) {
                Point currentScreenPos = amyFrame.getLocationOnScreen(); // 获取窗口在屏幕上的当前位置
                amyFrame.setLocation(currentScreenPos.x + e.getX() - initialClick.x,
                        currentScreenPos.y + e.getY() - initialClick.y); // 移动窗口
            }
        });
        amyFrame.addMouseListener(new MouseAdapter() {
            //右击打开菜单
            public void mouseReleased(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON3) {
                    JPopupMenu popupMenu = new JPopupMenu();

                    JMenuItem closeItem = new JMenuItem("关闭");
                    JMenuItem makeEat = new JMenuItem("进食");
                    JMenuItem shopItem = new JMenuItem("商店");


                    closeItem.addActionListener(e1 -> amyFrame.exitapp());
                    shopItem.addActionListener(e1 -> {ShopFrame.showShopFrame();});
                    makeEat.addActionListener(e1 -> {amy.makeEat();});

                    popupMenu.add(shopItem);
                    popupMenu.add(closeItem);
                    popupMenu.add(makeEat);

                    popupMenu.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });
        amyFrame.setVisible(true);
    }

    public DogFrame(String title) {
        super(title); // 调用超类构造方法设置窗口标题
    }
}