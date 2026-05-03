package de.uni_passau.fim.se2.sa.readability.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import weka.classifiers.Evaluation;
import weka.core.Attribute;
import weka.core.DenseInstance;
import weka.core.Instances;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ClassifyTest {

    private File tempCsv;

    @BeforeEach
    void setUp() throws IOException {
        tempCsv = File.createTempFile("test", ".csv");
        try (FileWriter writer = new FileWriter(tempCsv)) {
            writer.write("attr1,attr2,class\n");
            writer.write("1.0,2.0,A\n");
            writer.write("2.0,3.0,B\n");
            writer.write("3.0,4.0,A\n");
            writer.write("4.0,5.0,B\n");
        }
        tempCsv.deleteOnExit();
    }

    @Test
    void testLoadDataset() throws IOException {
        var dataset = Classify.loadDataset(tempCsv);
        assertNotNull(dataset);
        assertEquals(4, dataset.size());
        assertEquals("class", dataset.classAttribute().name());
    }

    @Test
    void testTrainAndEvaluate() throws Exception {
        ArrayList<Attribute> attributes = new ArrayList<>();
        attributes.add(new Attribute("attr1"));
        attributes.add(new Attribute("attr2"));
        ArrayList<String> classValues = new ArrayList<>();
        classValues.add("A");
        classValues.add("B");
        attributes.add(new Attribute("class", classValues));
        Instances data = new Instances("TestInstances", attributes, 0);
        data.setClassIndex(2);
        for (int i = 0; i < 10; i++) {
            double[] vals = {i, i + 1, i % 2};
            data.add(new DenseInstance(1.0, vals));
        }
        Evaluation eval = Classify.trainAndEvaluate(data);
        assertNotNull(eval);
        assertEquals(0, eval.getHeader().size());
    }

    @Test
    void testLoadDatasetThrowsOnNonexistentFile() {
        File nonExistent = new File("does_not_exist.csv");
        assertThrows(IOException.class, () -> Classify.loadDataset(nonExistent));
    }

    @Test
    void testLoadDatasetClassIndexIsLast() throws IOException {
        var dataset = Classify.loadDataset(tempCsv);
        assertEquals(dataset.numAttributes() - 1, dataset.classIndex());
    }

    @Test
    void testTrainAndEvaluateThrowsOnEmptyDataset() {
        ArrayList<Attribute> attributes = new ArrayList<>();
        attributes.add(new Attribute("attr1"));
        attributes.add(new Attribute("attr2"));
        ArrayList<String> classValues = new ArrayList<>();
        classValues.add("A");
        classValues.add("B");
        attributes.add(new Attribute("class", classValues));
        Instances data = new Instances("TestInstances", attributes, 0);
        data.setClassIndex(2);
        assertThrows(Exception.class, () -> Classify.trainAndEvaluate(data));
    }

    @Test
    void testTrainAndEvaluateWithSingleInstance() throws Exception {
        ArrayList<Attribute> attributes = new ArrayList<>();
        attributes.add(new Attribute("attr1"));
        attributes.add(new Attribute("attr2"));
        ArrayList<String> classValues = new ArrayList<>();
        classValues.add("A");
        classValues.add("B");
        attributes.add(new Attribute("class", classValues));
        Instances data = new Instances("TestInstances", attributes, 0);
        data.setClassIndex(2);
        double[] vals = {1.0, 2.0, 0.0};
        data.add(new DenseInstance(1.0, vals));
        assertThrows(Exception.class, () -> Classify.trainAndEvaluate(data));
    }

    @Test
    void testLoadDatasetWithDifferentClassValues() throws IOException {
        File csv = File.createTempFile("diffclass", ".csv");
        try (FileWriter writer = new FileWriter(csv)) {
            writer.write("attr1,attr2,class\n");
            writer.write("1.0,2.0,X\n");
            writer.write("2.0,3.0,Y\n");
        }
        var dataset = Classify.loadDataset(csv);
        assertNotNull(dataset);
        assertEquals(2, dataset.size());
        assertEquals("class", dataset.classAttribute().name());
        csv.deleteOnExit();
    }
}