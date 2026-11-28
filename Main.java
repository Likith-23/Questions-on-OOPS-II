import java.util.Arrays;

class Dataset{
    private double[] data;
    private int datasize;
    private double sum;

    public Dataset(){
        data = new double[100];
        datasize = 0;
        sum = 0;
    }

    public void add(double value){
        if (datasize == data.length) {
            System.out.println("Dataset is already full!");
            return;
        }
        data[datasize] = value;
        datasize++;
        sum += value;
    }

    public double GetAverage(){
        return (datasize == 0 ? 0: sum / datasize);
    }

    public double Getstandarddeviation(){
        if (datasize == 0) return 0;
        double mean = GetAverage();
        double sumofsquares = 0.0;
        for(int i =0 ; i<datasize; i++){
            double diff = data[i] - mean;
            sumofsquares += diff * diff;
        }
        return Math.sqrt(sumofsquares / datasize);
    }
    public static double calculateAverage(Dataset[] datasets){
        double total = 0.0;
        for (Dataset ds: datasets){
            total += ds.GetAverage();
        }
        return total / datasets.length;
    }
    @Override 
    public String toString(){
        return "DataSet{" +
        "data =" + Arrays.toString(data) + ", datasize = " + datasize + ", sum = "+ 
        "}";
    }
}

public class Main{
    public static void main(String[] args) {
        Dataset dataset =  new Dataset();
        dataset.add(10.0);
        dataset.add(3.7);
        dataset.add(4.5);
        System.out.println("Standard deviation: "+ dataset.Getstandarddeviation());

        Dataset d1 =  new Dataset();
        d1.add(10.0);
        d1.add(20.0);
        d1.add(30.0);
        Dataset d2 =  new Dataset();
        d2.add(20.0);
        d2.add(30.0);
        d2.add(40.0);
        Dataset d3 =  new Dataset();
        d3.add(50.0);
        d3.add(60.0);
        d3.add(75.0);

        Dataset[] datasets = {d1, d2, d3};
        System.out.println("Average of averages"+ 
        Dataset.calculateAverage(datasets));
    }
}