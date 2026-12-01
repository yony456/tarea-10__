import java.io.File;

import java.io.IOException;

import java.sql.ResultSet;

import java.sql.SQLException;

import java.util.ArrayList;



import weka.core.Attribute;

import weka.core.DenseInstance;

import weka.core.Instance;

import weka.core.Instances;

import weka.core.converters.ArffSaver;

public class DataSetUtil {
	public void generarDataSet() throws SQLException, IOException {

		ResultSet rs= AccesoDB.cargarRs();

		ArrayList<Attribute> atributos= new ArrayList<Attribute>();

		atributos.add(new Attribute("edad"));

		atributos.add(new Attribute("asistencia"));

		atributos.add(new Attribute("promedio"));

		ArrayList<String> conducta= new ArrayList<String>();

		conducta.add("buena");

		conducta.add("regular");

		conducta.add("mala");

		atributos.add(new Attribute("conducta", conducta));

		ArrayList<String> apoyo_familiar= new ArrayList<String>();

		apoyo_familiar.add("si");

		apoyo_familiar.add("no");

		atributos.add(new Attribute("apoyo_familiar", apoyo_familiar));

		ArrayList<String> abandono= new ArrayList<String>();

		abandono.add("si");

		abandono.add("no");

		atributos.add(new Attribute("abandono", abandono));



		Instances data= new Instances("riesgo", atributos, 0);

		data.setClassIndex(data.numAttributes()-1);



		while (rs.next()) {

		Instance instance= new DenseInstance(data.numAttributes());



		instance.setValue(atributos.get(0), rs.getInt("edad"));

		instance.setValue(atributos.get(1), rs.getInt("asistencia"));

		instance.setValue(atributos.get(2), rs.getDouble("promedio"));

		instance.setValue(atributos.get(3), rs.getString("conducta"));

		instance.setValue(atributos.get(4), rs.getString("apoyo_familiar"));

		instance.setValue(atributos.get(5), rs.getString("abandono"));//nuestro target (variable objetivo)

		 instance.setDataset(data);

		data.add(instance);

		}

		ArffSaver saver= new ArffSaver();

		saver.setInstances(data);

		saver.setFile(new File("data.arff"));

		saver.writeBatch();

		}
}
