package edu.mcw.rgd.strainFiles;

import edu.mcw.rgd.dao.impl.StrainDAO;
import edu.mcw.rgd.datamodel.StrainFiles;

import java.util.List;

public class DAO {

    private final StrainDAO sdao = new StrainDAO();

    public String getConnectionInfo() {
        return sdao.getConnectionInfo();
    }

    public List<StrainFiles> getStrainFiles() throws Exception {
        return sdao.getStrainFiles();
    }
}
