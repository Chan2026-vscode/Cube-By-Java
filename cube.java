import javax.swing.*;
import java.awt.*;

public class WireframeCube extends JPanel {
    private double angle = 0;
    
    // 立方体顶点
    private int[][] vertices = {
        {100, 100, 100}, {300, 100, 100}, {300, 300, 100}, {100, 300, 100}, // 前面
        {100, 100, 300}, {300, 100, 300}, {300, 300, 300}, {100, 300, 300}  // 后面
    };
    
    // 边（顶点连接关系）
    private int[][] edges = {
        {0,1}, {1,2}, {2,3}, {3,0}, // 前面
        {4,5}, {5,6}, {6,7}, {7,4}, // 后面
        {0,4}, {1,5}, {2,6}, {3,7}  // 连接前后
    };
    
    public WireframeCube() {
        setPreferredSize(new Dimension(600, 600));
        setBackground(Color.BLACK);
        
        // 动画
        new Timer(16, e -> {
            angle += 0.02;
            repaint();
        }).start();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.CYAN);
        g2d.setStroke(new BasicStroke(2));
        
        int[][] projected = new int[8][2];
        
        // 投影
        for (int i = 0; i < 8; i++) {
            double x = vertices[i][0] - 200;
            double y = vertices[i][1] - 200;
            double z = vertices[i][2] - 200;
            
            // 旋转
            double x1 = x * Math.cos(angle) - z * Math.sin(angle);
            double z1 = x * Math.sin(angle) + z * Math.cos(angle);
            double y1 = y;
            
            // 投影到2D
            double scale = 500 / (z1 + 500);
            projected[i][0] = (int)(x1 * scale + 300);
            projected[i][1] = (int)(y1 * scale + 300);
        }
        
        // 绘制边
        for (int[] edge : edges) {
            g2d.drawLine(projected[edge[0]][0], projected[edge[0]][1],
                        projected[edge[1]][0], projected[edge[1]][1]);
        }
        
        // 绘制顶点
        g2d.setColor(Color.RED);
        for (int i = 0; i < 8; i++) {
            g2d.fillOval(projected[i][0] - 4, projected[i][1] - 4, 8, 8);
        }
        
    }
    
    public static void main(String[] args) {
        JFrame frame = new JFrame("3D线框立方体");
        frame.add(new WireframeCube());
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
