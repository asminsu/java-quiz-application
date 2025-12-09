import javax.swing.*;
import java.awt.*;

public class RoundButton extends JButton {

    private Color bgColor;
    private Color borderColor;

    public RoundButton(String text, Color bgColor, Color borderColor) {
        super(text);
        this.bgColor = bgColor;
        this.borderColor = borderColor;

        setOpaque(false);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setForeground(Color.BLACK);
        setFont(new Font("SansSerif", Font.BOLD, 18));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(bgColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());

        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(3));
        g2.drawRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());

        g2.dispose();
        super.paintComponent(g);
    }
}


