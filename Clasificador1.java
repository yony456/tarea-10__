package ejercicio2;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

import weka.classifiers.Classifier;
import weka.classifiers.trees.J48;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.CSVLoader;
import weka.filters.Filter;
import weka.filters.unsupervised.attribute.NumericToNominal;

public class Clasificador1 {
    //método para cargar los datos de los CSV
    static Instances cargar(String ruta) throws Exception {
        CSVLoader l=new CSVLoader();
        l.setNoHeaderRowPresent(true);
        l.setSource(new File(ruta));//generar expcepción 1
        Instances d= l.getDataSet();
        NumericToNominal f=new NumericToNominal();
        f.setAttributeIndices("first");//configuración de los índices de atributos
        f.setInputFormat(d);//generar expcepción 2
        d= Filter.useFilter(d, f);//Aplicamos formato de conversión
        d.setClassIndex(0);//Variable objetivo
        return d;//Retornamos el dataset
    }

    public static void main(String[] args) throws Exception {
        Instances train= cargar("mnist_train.csv");//cargamos datos de entramiento
        Instances test= cargar("mnist_test.csv");//cargamos datos de prueba
        Classifier model= new J48();//creamos nuestro modelo (Árbol de Decisión J48)
        model.buildClassifier(train);//Entrenamos el modelo
        
        Instance muestra= test.get(0);//cambiar el índice para seleccionar otro dígito manuscrito
        double indice= model.classifyInstance(muestra);//Predicción del modelo: Devuelve un índice en
        String clase= test.classAttribute().value((int) indice);
        System.out.println("Predicción del modelo J48: "+clase);
        System.out.println("Etiqueta real: "+muestra.stringValue(0));
        
        BufferedImage img= new BufferedImage(28, 28, BufferedImage.TYPE_BYTE_GRAY);//Creamos la imagen de 28*28 en monocromático
        for (int i = 0; i < 784; i++) {//Iteramos cada celda de nuestra img
            img.getRaster().setSample(i%28, i/28, 0, muestra.value(i+1));//pasamos los valores de la muestra a la img. haciendo los recortes de x,y
        }
        //Mostramos la imagen como un icocoen la caja de mansale, obteniemdo la escala prporcional y escalando por 10 sus dimenciones
        JOptionPane.showMessageDialog(null, new ImageIcon(img.getScaledInstance(280, 280, Image.SCALE_FAST)));
    }
}
