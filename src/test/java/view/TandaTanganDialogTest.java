package view;

import java.awt.Component;
import java.awt.Container;
import java.awt.GraphicsEnvironment;
import java.awt.event.InputEvent;
import java.awt.event.MouseEvent;
import javax.swing.AbstractButton;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TandaTanganDialogTest {

    @Test
    void drawingThenSigningReturnsPng() throws Exception {
        Assumptions.assumeFalse(GraphicsEnvironment.isHeadless());
        final TandaTanganDialog[] holder = new TandaTanganDialog[1];

        SwingUtilities.invokeAndWait(() -> {
            TandaTanganDialog dialog = new TandaTanganDialog(null, "Penjualan",
                    "11 November 2026", "Semua", 13, 1000, "Pimpinan Toko");
            SignaturePad pad = dialog.getSignaturePad();
            assertNotNull(pad);
            assertTrue(pad.isEmpty());
            draw(pad, 20, 100, 120, 40, 240, 110, 340, 50);

            AbstractButton btn = findButton(dialog, "Tandatangani");
            assertNotNull(btn, "tombol Tandatangani harus ada");
            btn.doClick();

            assertTrue(dialog.disetujui());
            assertNotNull(dialog.getTtdPng());
            holder[0] = dialog;
        });

        SwingUtilities.invokeAndWait(holder[0]::dispose);
    }

    @Test
    void unsignedDialogHasNoPng() throws Exception {
        Assumptions.assumeFalse(GraphicsEnvironment.isHeadless());
        final TandaTanganDialog[] holder = new TandaTanganDialog[1];

        SwingUtilities.invokeAndWait(() -> {
            TandaTanganDialog dialog = new TandaTanganDialog(null, "Retur Penjualan",
                    "01 November 2026 s.d. 30 November 2026", "Semua", 5, 500, "Pimpinan Toko");
            assertFalse(dialog.disetujui());
            assertNull(dialog.getTtdPng());
            holder[0] = dialog;
        });

        SwingUtilities.invokeAndWait(holder[0]::dispose);
    }

    @Test
    void adminModeUsesAdminRole() throws Exception {
        Assumptions.assumeFalse(GraphicsEnvironment.isHeadless());
        final TandaTanganDialog[] holder = new TandaTanganDialog[1];

        SwingUtilities.invokeAndWait(() -> {
            TandaTanganDialog dialog = new TandaTanganDialog(null, "Penjualan",
                    "11 November 2026", "Semua", 13, 1000, "Admin Toko", "Admin");
            assertEquals("Admin", dialog.getPeran());
            assertNotNull(find(dialog, "ttd_judul"));
            assertNotNull(find(dialog, "ttd_peran"));
            AbstractButton btn = (AbstractButton) find(dialog, "ttd_setuju");
            assertNotNull(btn);
            assertEquals("Ajukan", btn.getText());
            holder[0] = dialog;
        });

        SwingUtilities.invokeAndWait(holder[0]::dispose);
    }

    private static Component find(Container root, String name) {
        for (Component c : root.getComponents()) {
            if (name.equals(c.getName())) {
                return c;
            }
            if (c instanceof Container) {
                Component found = find((Container) c, name);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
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

    private static AbstractButton findButton(Container root, String text) {
        for (Component c : root.getComponents()) {
            if (c instanceof AbstractButton
                    && text.equals(((AbstractButton) c).getText())) {
                return (AbstractButton) c;
            }
            if (c instanceof Container) {
                AbstractButton found = findButton((Container) c, text);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }
}
