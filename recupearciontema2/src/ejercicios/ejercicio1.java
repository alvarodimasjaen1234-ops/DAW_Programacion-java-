package ejercicios;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.Plot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {
        System.out.println("Elige la orientación de las barras (1.Horizontal/2.vertical");
        String opcion=new Scanner(System.in).nextLine();

        //conjunto de datos
        DefaultCategoryDataset defaultCategoryDataset=new DefaultCategoryDataset();
        defaultCategoryDataset.addValue(87.3,"Grado medio SMR","Menores de 20");
        defaultCategoryDataset.addValue(12.7,"Grado medio SMR","Entre 20 y 30");
        defaultCategoryDataset.addValue(0.0,"Grado medio SMR","Entre 30 y 40");
        defaultCategoryDataset.addValue(0.0,"Grado medio SMR","Mayores de 40");
        defaultCategoryDataset.addValue(30.8,"Grado superior DAM","Menores de 20");
        defaultCategoryDataset.addValue(40.6,"Grado superior DAM","Menores de 20");
        defaultCategoryDataset.addValue(20.2,"Grado superior DAM","Menores de 20");
        defaultCategoryDataset.addValue(8.4,"Grado superior DAM","Menores de 20");
        defaultCategoryDataset.addValue(27.3,"Grado superior DAW","Menores de 20");
        defaultCategoryDataset.addValue(37.9,"Grado superior DAW","Menores de 20");
        defaultCategoryDataset.addValue(25.6,"Grado superior DAW","Menores de 20");
        defaultCategoryDataset.addValue(9.2,"Grado superior DAW","Menores de 20");

        //gráfico
        if (opcion.equals("1")) {
            JFreeChart chartFactory=ChartFactory.createBarChart("Distribuición de alumnado por edad", "Ciclo FP","Porcentaje",defaultCategoryDataset,PlotOrientation.HORIZONTAL,true,false,false);
            BufferedImage bufferedImage=chartFactory.createBufferedImage(640,480);
            File file=new File("graficoBarras.png");
            try {
                ImageIO imageIO=ImageIO.write(bufferedImage,"png",file);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        } else if (opcion.equals("2")) {
            JFreeChart chartFactory=ChartFactory.createBarChart("Distribuición de alumnado por edad", "Ciclo FP","Porcentaje",defaultCategoryDataset,PlotOrientation.VERTICAL,true,false,false);
        }
        //creo desktop open para abrir el archivo
        Desktop desktop=
    }
}
