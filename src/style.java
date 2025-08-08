import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class style {
    public void setLabel(JLabel label) {
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setBackground(Color.gray);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setOpaque(true);
    }

    public void cancel_button(JButton button) {
        button.setBackground(Color.red);
        button.setForeground(Color.white);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setFocusPainted(false);
    }

    public void accept_button(JButton button) {
        button.setBackground(Color.green);
        button.setForeground(Color.white);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setFocusPainted(false);
    }

    public void formatlabel(JLabel label, JPanel panel, JPanel underpanel, JLabel img, JButton button) {
        panel.removeAll();
        underpanel.removeAll();
        panel.add(img);
        underpanel.add(label);
        underpanel.add(button);
        panel.add(underpanel, BorderLayout.SOUTH);
        panel.revalidate();
        panel.repaint();
    }
    
    public ImageIcon resizeimg(String path, int width, int height) {
        ImageIcon img = new ImageIcon(path);
        Image newimg = img.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(newimg);
    }

    public void empty_button(JButton button) {
        button.setBackground(Color.gray);
        button.setForeground(Color.white);
        button.setFont(new Font("Arial", Font.PLAIN, 18));
        button.setFocusPainted(false);
    }

    public void empty_customer(JPanel panel, JLabel img, JLabel label, JPanel underpanel, JButton button) {
        panel.removeAll();
        underpanel.removeAll();
        underpanel.add(label);
        empty_button(button);
        underpanel.add(button);
        panel.add(img, BorderLayout.SOUTH);
        panel.add(underpanel);
    }
}
