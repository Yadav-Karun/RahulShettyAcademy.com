package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	private static ExtentReports extentReport;

	public static ExtentReports HTMReport() {
		if (extentReport == null) {
			String HTMLFilePath = System.getProperty("user.dir") + File.separator + "HTMLExtentReport" + File.separator
					+ "RahulShettyAcademy.html";

			ExtentSparkReporter sparkReporter = new ExtentSparkReporter(HTMLFilePath);
			sparkReporter.config().setDocumentTitle("RahulShettyAcademy");
			sparkReporter.config().setReportName("RahulShettyAcademy - Report");

			extentReport = new ExtentReports();
			extentReport.attachReporter(sparkReporter);
			extentReport.setSystemInfo("Tester", "Karun Yadav");

			String windowSTime = new SimpleDateFormat("YYYY-MM-DD:HH:MM:SS").format(new Date());
			extentReport.setSystemInfo("Execution Time (Windows)", windowSTime);
		}

		return extentReport;
	}
}
