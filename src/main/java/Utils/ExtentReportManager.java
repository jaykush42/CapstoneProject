package Utils;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
    private static ExtentReports extentReports;
    public static ExtentReports getExtentReports() throws Exception {
        if(extentReports==null){
            ExtentSparkReporter spark=new ExtentSparkReporter("target/Reports/ExtentReport.html");
            spark.config().setDocumentTitle(ConfigFileReader.properties("reportTitle"));
            spark.config().setReportName(ConfigFileReader.properties("reportName"));

            extentReports=new ExtentReports();
            extentReports.attachReporter(spark);
        }
        return extentReports;
    }
}

