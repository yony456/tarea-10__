import weka.classifiers.Classifier;

import weka.classifiers.trees.J48;

import weka.core.DenseInstance;

import weka.core.Instance;

import weka.core.Instances;

import weka.core.converters.ConverterUtils.DataSource;



public class Ejecutable {

public static void main(String[] args) throws Exception {

DataSetUtil util= new DataSetUtil();

util.generarDataSet();

System.out.println("---DATASET CREADO CORRECTAMENTE!!!---");

//---CLASIFICACIÓN DE PRUEBA---

 Instances data= DataSource.read("data.arff");

data.setClassIndex(data.numAttributes()-1);



Classifier model= new J48();

model.buildClassifier(data);



Instance muestra=new DenseInstance(data.numAttributes());

muestra.setDataset(data);

muestra.setValue(0, 18);

muestra.setValue(1, 60);

muestra.setValue(2, 5.5);

muestra.setValue(3, "regular");

muestra.setValue(4, "no");





double indice = model.classifyInstance(muestra);

String clase= data.classAttribute().value((int) indice);

System.out.println(clase);

System.out.println(model);

}

}

Escribir mensaje
