package view;

import java.awt.event.InputEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SignaturePadTest {

    @Test
    void emptyPadHasNoImage() {
        SignaturePad pad = new SignaturePad();
        assertTrue(pad.isEmpty());
        assertNull(pad.toPngBytes());
    }

    @Test
    void mouseDrawingProducesTransparentPng() throws Exception {
        SignaturePad pad = new SignaturePad();
        pad.setSize(400, 150);
        draw(pad, 20, 100, 120, 40, 240, 110, 340, 50);

        assertFalse(pad.isEmpty());
        byte[] png = pad.toPngBytes();
        assertNotNull(png);
        BufferedImage img = ImageIO.read(new ByteArrayInputStream(png));
        assertNotNull(img);
        assertTrue(img.getWidth() > 0 && img.getHeight() > 0);
        assertEquals(0, img.getRGB(0, 0) >>> 24, "pojok PNG harus transparan");
        assertTrue(hasInk(img), "PNG harus memuat piksel goresan");
    }

    @Test
    void undoRemovesOneStrokeAndClearRemovesAll() {
        SignaturePad pad = new SignaturePad();
        pad.setSize(400, 150);
        draw(pad, 10, 10, 100, 100);
        draw(pad, 200, 20, 300, 120);
        assertEquals(2, pad.getStrokeCount());

        pad.undo();
        assertEquals(1, pad.getStrokeCount());
        assertFalse(pad.isEmpty());

        pad.clear();
        assertEquals(0, pad.getStrokeCount());
        assertTrue(pad.isEmpty());
    }

    @Test
    void penWidthIsClamped() {
        SignaturePad pad = new SignaturePad();
        pad.setPenWidth(0);
        assertEquals(1, pad.getPenWidth());
        pad.setPenWidth(99);
        assertEquals(8, pad.getPenWidth());
    }

    @Test
    void strokeEndingOutsideCanvasStillRenders() {
        SignaturePad pad = new SignaturePad();
        pad.setSize(400, 150);
        draw(pad, 20, 20, 500, 300);

        assertFalse(pad.isEmpty());
        assertNotNull(pad.toPngBytes());
    }

    private static void draw(SignaturePad pad, int... xy) {
        long when = System.currentTimeMillis();
        pad.dispatchEvent(new MouseEvent(pad, MouseEvent.MOUSE_PRESSED, when,
                InputEvent.BUTTON1_DOWN_MASK, xy[0], xy[1], 1, false,
                MouseEvent.BUTTON1));
        for (int i = 2; i + 1 < xy.length; i += 2) {
            pad.dispatchEvent(new MouseEvent(pad, MouseEvent.MOUSE_DRAGGED, when,
                    InputEvent.BUTTON1_DOWN_MASK, xy[i], xy[i + 1], 0, false,
                    MouseEvent.NOBUTTON));
        }
        int last = xy.length - 2;
        pad.dispatchEvent(new MouseEvent(pad, MouseEvent.MOUSE_RELEASED, when, 0,
                xy[last], xy[last + 1], 1, false, MouseEvent.BUTTON1));
    }

    private static boolean hasInk(BufferedImage img) {
        for (int y = 0; y < img.getHeight(); y++) {
            for (int x = 0; x < img.getWidth(); x++) {
                if ((img.getRGB(x, y) >>> 24) != 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
