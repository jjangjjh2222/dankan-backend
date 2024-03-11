package com.dankan.core.common;
import com.fasterxml.uuid.Generators;
import com.fasterxml.uuid.impl.TimeBasedGenerator;

import java.util.UUID;

public class DkUniq {
    public String simpleUniq(){
        UUID uuid = UUID.randomUUID();
        String simpleUuid = uuid.toString();
        return simpleUuid;
    }

    public String mysqlUniq(){
        TimeBasedGenerator uuidGenerator = Generators.timeBasedGenerator();
        String mysqlUuid = uuidGenerator.generate().toString().replaceAll("-","");
        return mysqlUuid;
    }
}
