package openclosed.bad;

public class MonitorService {

    public void monitor(String metricType){

        if("cpu".equalsIgnoreCase(metricType)){
            //monitor cpu metrics
        }
        else if("disk".equalsIgnoreCase(metricType)){
            //monitor disk metrics
        }
        else if("memory".equalsIgnoreCase(metricType)){
            //monitor memory metrics
        }
    }
}
