package com.afrunt.jach.metadata;

import com.afrunt.beanmetadata.Metadata;
import com.afrunt.jach.annotation.ACHRecordType;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class ACHMetadata extends Metadata<ACHBeanMetadata, ACHFieldMetadata> {
    private final Map<String, Set<ACHBeanMetadata>> typesForRecordTypeCodeCache = new HashMap<>();
    private Set<ACHBeanMetadata> achBeansMetadata;

    private final Set<Class<?>> extraRegisteredTypes = new HashSet<>();

    public ACHMetadata registerType(Class<?> clazz) {
        extraRegisteredTypes.add(clazz);
        achBeansMetadata = null;
        typesForRecordTypeCodeCache.clear();
        return this;
    }

    public Set<ACHBeanMetadata> getACHBeansMetadata() {
        if (achBeansMetadata == null) {
            Set<ACHBeanMetadata> scanned = getAnnotatedWith(ACHRecordType.class);

            Set<ACHBeanMetadata> manual = extraRegisteredTypes.stream()
                    .filter(c -> c.isAnnotationPresent(ACHRecordType.class))
                    .map(this::getBeanMetadata)
                    .collect(Collectors.toSet());

            achBeansMetadata = new HashSet<>();
            achBeansMetadata.addAll(scanned);
            achBeansMetadata.addAll(manual);
        }
        return achBeansMetadata;
    }

    public Set<ACHBeanMetadata> typesForRecordTypeCode(String recordTypeCode) {
        Set<ACHBeanMetadata> types;
        if (!typesForRecordTypeCodeCache.containsKey(recordTypeCode)) {
            types = getACHBeansMetadata().stream()
                    .filter(b -> b.recordTypeCodeIs(recordTypeCode))
                    .collect(Collectors.toSet());
            typesForRecordTypeCodeCache.put(recordTypeCode, types);
        } else {
            types = typesForRecordTypeCodeCache.get(recordTypeCode);
        }

        return types;
    }
}
