package edu.mcw.rgd.strainFiles;

import edu.mcw.rgd.process.Utils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.core.io.FileSystemResource;

public class Manager {

    public static void main(String[] args) throws Exception {

        Logger log = LogManager.getLogger("status");
        long time0 = System.currentTimeMillis();

        try {
            DefaultListableBeanFactory bf = new DefaultListableBeanFactory();
            new XmlBeanDefinitionReader(bf).loadBeanDefinitions(new FileSystemResource("properties/AppConfigure.xml"));

            StrainFile manager = (StrainFile) (bf.getBean("strainFile"));
            manager.run();

            log.info("=== OK === elapsed time: " + Utils.formatElapsedTime(time0, System.currentTimeMillis()));
        } catch (Exception e) {
            Utils.printStackTrace(e, log);
            log.info("=== FAILED === elapsed time: " + Utils.formatElapsedTime(time0, System.currentTimeMillis()));
            throw e;
        }
    }
}
