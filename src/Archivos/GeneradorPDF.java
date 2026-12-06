package Archivos;

import Control.Receta;
import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.colors.Color;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.events.Event;
import com.itextpdf.kernel.events.IEventHandler;
import com.itextpdf.kernel.events.PdfDocumentEvent;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.geom.Rectangle;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfPage;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.HorizontalAlignment;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.UnitValue;
import com.itextpdf.layout.property.VerticalAlignment;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public final class GeneradorPDF {

    // Paleta de colores gastronómica (hace juego con tu GUI)
    private static final Color COLOR_FONDO = new DeviceRgb(253, 248, 242);      // Crema cálido
    private static final Color COLOR_PRIMARIO = new DeviceRgb(110, 25, 25);     // Vino / Terracota oscuro
    private static final Color COLOR_ACENTO = new DeviceRgb(198, 134, 66);      // Dorado / Canela
    private static final Color COLOR_TARJETA = new DeviceRgb(255, 255, 255);    // Blanco puro
    private static final Color COLOR_TEXTO = new DeviceRgb(45, 45, 45);         // Gris carbón
    private static final Color COLOR_SUBTEXTO = new DeviceRgb(115, 105, 95);    // Gris cálido

    private GeneradorPDF() { }

    public static void generar(Receta receta, BufferedImage imagen, File destino) throws IOException {
        if (destino.getParentFile() != null) {
            destino.getParentFile().mkdirs();
        }

        PdfWriter writer = new PdfWriter(destino);
        PdfDocument pdfDoc = new PdfDocument(writer);
        pdfDoc.setDefaultPageSize(PageSize.A4);

        // Evento que pinta el fondo crema, marco decorativo y pie de página en CADA hoja
        pdfDoc.addEventHandler(PdfDocumentEvent.START_PAGE, new FondoYMarcoHandler(receta.getClave()));

        Document doc = new Document(pdfDoc);
        doc.setMargins(45, 45, 50, 45);

        PdfFont fuenteNegrita = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
        PdfFont fuenteNormal = PdfFontFactory.createFont(StandardFonts.HELVETICA);
        PdfFont fuenteItalica = PdfFontFactory.createFont(StandardFonts.HELVETICA_OBLIQUE);

        // 1. BANNER SUPERIOR (Título y Categoría)
        Table banner = new Table(UnitValue.createPercentArray(new float[]{1})).useAllAvailableWidth();
        Cell celdaBanner = new Cell()
                .setBackgroundColor(COLOR_PRIMARIO)
                .setBorder(new SolidBorder(COLOR_ACENTO, 2f))
                .setPadding(16)
                .setTextAlignment(TextAlignment.CENTER);

        celdaBanner.add(new Paragraph("RECETARIO CULINARIO")
                .setFont(fuenteNegrita)
                .setFontSize(9)
                .setFontColor(COLOR_ACENTO)
                .setCharacterSpacing(2f)
                .setMarginBottom(4));

        celdaBanner.add(new Paragraph(receta.getNombre().toUpperCase())
                .setFont(fuenteNegrita)
                .setFontSize(20)
                .setFontColor(COLOR_TARJETA)
                .setMarginBottom(4));

        celdaBanner.add(new Paragraph("Categoría: " + receta.getCategoria().getNombre())
                .setFont(fuenteItalica)
                .setFontSize(11)
                .setFontColor(new DeviceRgb(245, 230, 215)));

        banner.addCell(celdaBanner);
        doc.add(banner);

        // 2. BARRA DE METADATOS (Clave, Tiempo, Porciones)
        Table metaTabla = new Table(UnitValue.createPercentArray(new float[]{1, 1, 1})).useAllAvailableWidth();
        metaTabla.setMarginTop(10);
        metaTabla.setMarginBottom(14);

        metaTabla.addCell(crearCeldaMeta("CLAVE", receta.getClave(), fuenteNegrita, fuenteNormal));
        metaTabla.addCell(crearCeldaMeta("TIEMPO DE COCCIÓN", receta.getTiempoCoccion() + " minutos", fuenteNegrita, fuenteNormal));
        metaTabla.addCell(crearCeldaMeta("PORCIONES", receta.getPorciones() + " porciones", fuenteNegrita, fuenteNormal));
        doc.add(metaTabla);

        // 3. IMAGEN DE LA RECETA (Centrada y enmarcada)
        if (imagen != null) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(imagen, "png", baos);
            Image imgPdf = new Image(ImageDataFactory.create(baos.toByteArray()));
            imgPdf.setMaxWidth(260);
            imgPdf.setMaxHeight(185);
            imgPdf.setHorizontalAlignment(HorizontalAlignment.CENTER);

            Table marcoImg = new Table(UnitValue.createPercentArray(new float[]{1}))
                    .setHorizontalAlignment(HorizontalAlignment.CENTER)
                    .setMarginBottom(16);

            Cell celdaImg = new Cell()
                    .add(imgPdf)
                    .setBackgroundColor(COLOR_TARJETA)
                    .setBorder(new SolidBorder(COLOR_ACENTO, 1.5f))
                    .setPadding(6)
                    .setHorizontalAlignment(HorizontalAlignment.CENTER);

            marcoImg.addCell(celdaImg);
            doc.add(marcoImg);
        }

        // 4. SECCIÓN DE INGREDIENTES (Tarjeta organizada)
        Table tablaIngredientes = new Table(UnitValue.createPercentArray(new float[]{1})).useAllAvailableWidth();
        tablaIngredientes.setMarginBottom(14);

        Cell headerIng = new Cell()
                .add(new Paragraph("INGREDIENTES")
                        .setFont(fuenteNegrita)
                        .setFontSize(13)
                        .setFontColor(COLOR_TARJETA))
                .setBackgroundColor(COLOR_PRIMARIO)
                .setBorder(Border.NO_BORDER)
                .setPaddingLeft(12)
                .setPaddingTop(6)
                .setPaddingBottom(6);
        tablaIngredientes.addCell(headerIng);

        Cell cuerpoIng = new Cell()
                .setBackgroundColor(COLOR_TARJETA)
                .setBorder(new SolidBorder(COLOR_ACENTO, 1f))
                .setPadding(12);

        for (String ing : receta.getListaIngredientes()) {
            cuerpoIng.add(new Paragraph("•  " + ing)
                    .setFont(fuenteNormal)
                    .setFontSize(10.5f)
                    .setFontColor(COLOR_TEXTO)
                    .setMarginBottom(3));
        }
        tablaIngredientes.addCell(cuerpoIng);
        doc.add(tablaIngredientes);

        // 5. SECCIÓN DE MODO DE PREPARACIÓN
        Table tablaPasos = new Table(UnitValue.createPercentArray(new float[]{1})).useAllAvailableWidth();

        Cell headerPasos = new Cell()
                .add(new Paragraph("MODO DE PREPARACIÓN")
                        .setFont(fuenteNegrita)
                        .setFontSize(13)
                        .setFontColor(COLOR_TARJETA))
                .setBackgroundColor(COLOR_PRIMARIO)
                .setBorder(Border.NO_BORDER)
                .setPaddingLeft(12)
                .setPaddingTop(6)
                .setPaddingBottom(6);
        tablaPasos.addCell(headerPasos);

        Cell cuerpoPasos = new Cell()
                .setBackgroundColor(COLOR_TARJETA)
                .setBorder(new SolidBorder(COLOR_ACENTO, 1f))
                .setPadding(12);

        int pasoNum = 1;
        for (String paso : receta.getListaPasos()) {
            Paragraph p = new Paragraph()
                    .add(new Paragraph("Paso " + pasoNum++ + ": ")
                            .setFont(fuenteNegrita)
                            .setFontColor(COLOR_PRIMARIO))
                    .add(new Paragraph(paso)
                            .setFont(fuenteNormal)
                            .setFontColor(COLOR_TEXTO))
                    .setFontSize(10.5f)
                    .setMarginBottom(6);
            cuerpoPasos.add(p);
        }
        tablaPasos.addCell(cuerpoPasos);
        doc.add(tablaPasos);

        doc.close();
    }

    private static Cell crearCeldaMeta(String etiqueta, String valor, PdfFont bold, PdfFont regular) {
        return new Cell()
                .setBackgroundColor(COLOR_TARJETA)
                .setBorder(new SolidBorder(COLOR_ACENTO, 1f))
                .setPadding(8)
                .setTextAlignment(TextAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .add(new Paragraph(etiqueta)
                        .setFont(bold)
                        .setFontSize(8)
                        .setFontColor(COLOR_SUBTEXTO)
                        .setMarginBottom(2))
                .add(new Paragraph(valor)
                        .setFont(bold)
                        .setFontSize(11)
                        .setFontColor(COLOR_PRIMARIO));
    }

    /** Dibuja el color de fondo, marco doble y pie de página en cada página generada. */
    private static class FondoYMarcoHandler implements IEventHandler {
        private final String claveReceta;

        FondoYMarcoHandler(String claveReceta) {
            this.claveReceta = claveReceta;
        }

        @Override
        public void handleEvent(Event event) {
            PdfDocumentEvent docEvent = (PdfDocumentEvent) event;
            PdfDocument pdfDoc = docEvent.getDocument();
            PdfPage page = docEvent.getPage();
            Rectangle pageSize = page.getPageSize();
            int numPagina = pdfDoc.getPageNumber(page);

            PdfCanvas canvas = new PdfCanvas(page.newContentStreamBefore(), page.getResources(), pdfDoc);

            // 1. Fondo crema en toda la hoja
            canvas.saveState()
                    .setFillColor(COLOR_FONDO)
                    .rectangle(0, 0, pageSize.getWidth(), pageSize.getHeight())
                    .fill()
                    .restoreState();

            // 2. Marco exterior vino y marco interior dorado
            canvas.saveState()
                    .setStrokeColor(COLOR_PRIMARIO)
                    .setLineWidth(2f)
                    .rectangle(22, 22, pageSize.getWidth() - 44, pageSize.getHeight() - 44)
                    .stroke()
                    .setStrokeColor(COLOR_ACENTO)
                    .setLineWidth(0.8f)
                    .rectangle(26, 26, pageSize.getWidth() - 52, pageSize.getHeight() - 52)
                    .stroke()
                    .restoreState();

            // 3. Pie de página
            try {
                PdfFont font = PdfFontFactory.createFont(StandardFonts.HELVETICA);
                canvas.beginText()
                        .setFontAndSize(font, 8.5f)
                        .setFillColor(COLOR_SUBTEXTO)
                        .moveText(45, 32)
                        .showText("Recetario POO  •  Ficha técnica de receta (" + claveReceta + ")")
                        .moveText(pageSize.getWidth() - 140, 0)
                        .showText("Página " + numPagina)
                        .endText();
            } catch (IOException ignored) { }

            canvas.release();
        }
    }
}