package view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * Area gambar tanda tangan dengan mouse. Goresan disimpan sebagai daftar titik
 * dan dapat diekspor menjadi PNG transparan yang sudah dipotong ke area gambar.
 */
public class SignaturePad extends JPanel {

    private static final int PADDING = 4;
    private static final int SCALE = 2;

    private final List<Stroke> strokes = new ArrayList<>();
    private Color penColor = Color.BLACK;
    private int penWidth = 3;
    private Stroke active;

    public SignaturePad() {
        setOpaque(true);
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(420, 150));
        setMinimumSize(new Dimension(240, 110));

        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!SwingUtilities.isLeftMouseButton(e)) {
                    return;
                }
                active = new Stroke(penColor, penWidth);
                active.points.add(e.getPoint());
                strokes.add(active);
                repaint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (active == null) {
                    return;
                }
                active.points.add(e.getPoint());
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (active == null) {
                    return;
                }
                active.points.add(e.getPoint());
                active = null;
                repaint();
            }
        };
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
    }

    public void setPenColor(Color color) {
        if (color != null) {
            this.penColor = color;
        }
    }

    public Color getPenColor() {
        return penColor;
    }

    public void setPenWidth(int width) {
        this.penWidth = Math.max(1, Math.min(8, width));
    }

    public int getPenWidth() {
        return penWidth;
    }

    public void clear() {
        strokes.clear();
        active = null;
        repaint();
    }

    public void undo() {
        if (!strokes.isEmpty()) {
            strokes.remove(strokes.size() - 1);
            active = null;
            repaint();
        }
    }

    public boolean isEmpty() {
        return strokes.isEmpty();
    }

    public int getStrokeCount() {
        return strokes.size();
    }

    /**
     * @return PNG transparan berisi goresan, atau null jika canvas kosong.
     */
    public byte[] toPngBytes() {
        if (strokes.isEmpty()) {
            return null;
        }
        double minX = Double.MAX_VALUE;
        double minY = Double.MAX_VALUE;
        double maxX = -Double.MAX_VALUE;
        double maxY = -Double.MAX_VALUE;
        int maxWidth = 1;
        for (Stroke stroke : strokes) {
            maxWidth = Math.max(maxWidth, stroke.width);
            for (Point p : stroke.points) {
                minX = Math.min(minX, p.x);
                minY = Math.min(minY, p.y);
                maxX = Math.max(maxX, p.x);
                maxY = Math.max(maxY, p.y);
            }
        }
        double pad = PADDING + maxWidth / 2.0;
        minX -= pad;
        minY -= pad;
        maxX += pad;
        maxY += pad;

        int width = Math.max(1, (int) Math.ceil((maxX - minX) * SCALE));
        int height = Math.max(1, (int) Math.ceil((maxY - minY) * SCALE));
        BufferedImage image = new BufferedImage(width, height,
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.scale(SCALE, SCALE);
            g2.translate(-minX, -minY);
            paintStrokes(g2);
        } finally {
            g2.dispose();
        }

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            ImageIO.write(image, "png", out);
            return out.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException("Gagal membuat PNG tanda tangan", e);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            paintStrokes(g2);
        } finally {
            g2.dispose();
        }
    }

    private void paintStrokes(Graphics2D g2) {
        for (Stroke stroke : strokes) {
            g2.setColor(stroke.color);
            g2.setStroke(new BasicStroke(stroke.width, BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND));
            if (stroke.points.size() == 1) {
                Point p = stroke.points.get(0);
                double r = Math.max(1, stroke.width / 2.0);
                g2.fill(new java.awt.geom.Ellipse2D.Double(p.x - r, p.y - r,
                        r * 2, r * 2));
                continue;
            }
            Path2D path = new Path2D.Double();
            Point first = stroke.points.get(0);
            path.moveTo(first.x, first.y);
            for (int i = 1; i < stroke.points.size(); i++) {
                Point p = stroke.points.get(i);
                path.lineTo(p.x, p.y);
            }
            g2.draw(path);
        }
    }

    private static final class Stroke {
        private final List<Point> points = new ArrayList<>();
        private final Color color;
        private final int width;

        private Stroke(Color color, int width) {
            this.color = color;
            this.width = width;
        }
    }
}
