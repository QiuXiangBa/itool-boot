package cn.org.itool.oss;

import cn.org.itool.oss.po.StsTokenInfo;
import cn.org.itool.oss.strategy.OssStrategy;

public class OssService {

    private final OssStrategy ossStrategy;

    public String upload(String base64, String objectName){
        return ossStrategy.upload(base64, objectName);
    }

    public String upload(byte[] bytes, String objectName){
        return ossStrategy.upload(bytes, objectName);
    }

    public StsTokenInfo ossStsTokenPut(String dir) {return ossStrategy.ossStsTokenPut(dir);}

    public StsTokenInfo ossStsTokenPutFull(String path) {
        return ossStrategy.ossStsTokenPutFull(path);
    }


    public OssService(OssStrategy ossStrategy) {
        this.ossStrategy = ossStrategy;
    }
}
