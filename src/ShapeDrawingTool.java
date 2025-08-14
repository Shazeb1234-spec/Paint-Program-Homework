import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class ShapeDrawingTool extends JFrame {
    private String currentShape = ""; // "rectangle" or "triangle"
    private int startX, startY, endX, endY;
    private boolean isDrawing = false;

    // List to store drawn shapes
    private List<DrawableShape> shapes = new ArrayList<>();

    public ShapeDrawingTool() {
        setTitle("Shape Drawing Tool");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        DrawingPanel panel = new DrawingPanel();
        add(panel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton rectButton = new JButton("Draw Rectangle");
        JButton triangleButton = new JButton("Draw Triangle");

        rectButton.addActionListener(e -> currentShape = "rectangle");
        triangleButton.addActionListener(e -> currentShape = "triangle");

        buttonPanel.add(rectButton);
        buttonPanel.add(triangleButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Mouse events
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!currentShape.isEmpty()) {
                    startX = e.getX();
                    startY = e.getY();
                    isDrawing = true;
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (isDrawing) {
                    endX = e.getX();
                    endY = e.getY();
                    isDrawing = false;

                    // Save the shape to the list
                    shapes.add(new DrawableShape(currentShape, startX, startY, endX, endY));

                    panel.repaint();
                }
            }
        });

        panel.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (isDrawing) {
                    endX = e.getX();
                    endY = e.getY();
                    panel.repaint();
                }
            }
        });
    }

    // Panel for drawing
    private class DrawingPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            // Draw all saved shapes
            for (DrawableShape shape : shapes) {
                shape.draw(g);
            }

            // Draw current shape preview
            if (isDrawing && !currentShape.isEmpty()) {
                g.setColor(Color.BLUE);
                int x = Math.min(startX, endX);
                int y = Math.min(startY, endY);
                int width = Math.abs(startX - endX);
                int height = Math.abs(startY - endY);

                if (currentShape.equals("rectangle")) {
                    g.drawRect(x, y, width, height);
                } else if (currentShape.equals("triangle")) {
                    int[] xPoints = {startX, endX, (startX + endX) / 2};
                    int[] yPoints = {endY, endY, startY};
                    g.drawPolygon(xPoints, yPoints, 3);
                }
            }
        }
    }

    // Shape data structure
    private static class DrawableShape {
        String type;
        int startX, startY, endX, endY;

        DrawableShape(String type, int startX, int startY, int endX, int endY) {
            this.type = type;
            this.startX = startX;
            this.startY = startY;
            this.endX = endX;
            this.endY = endY;
        }

        void draw(Graphics g) {
            g.setColor(Color.BLUE);
            int x = Math.min(startX, endX);
            int y = Math.min(startY, endY);
            int width = Math.abs(startX - endX);
            int height = Math.abs(startY - endY);

            if (type.equals("rectangle")) {
                g.drawRect(x, y, width, height);
            } else if (type.equals("triangle")) {
                int[] xPoints = {startX, endX, (startX + endX) / 2};
                int[] yPoints = {endY, endY, startY};
                g.drawPolygon(xPoints, yPoints, 3);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ShapeDrawingTool().setVisible(true));
    }
}
