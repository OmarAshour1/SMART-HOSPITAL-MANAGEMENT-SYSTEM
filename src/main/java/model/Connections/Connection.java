
package model.Connections;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public abstract class Connection<T> {

    private final ObjectMapper mapper;
    private Path databaseFile;
    private TypeReference<T> valueType;

    protected Connection(TypeReference<T> typeRef) {
        mapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                .enable(SerializationFeature.INDENT_OUTPUT)
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);

        valueType = typeRef;
    }

    protected Connection(Path filePath, String filename, TypeReference<T> typeRef) throws IOException {
        this.valueType = typeRef;

        mapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                .enable(SerializationFeature.INDENT_OUTPUT)
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);

        databaseFile = filePath.resolve(filename);

        if (Files.notExists(filePath)) {
            write(defaultValue());
        }
    }

    protected abstract File getFolder();

    protected abstract T defaultValue();

    public final T read() throws IOException {
        if (Files.notExists(databaseFile) || Files.size(databaseFile) == 0) {
            return defaultValue();
        }

        return mapper.readValue(databaseFile.toFile(), valueType);
    }

    public final void write(T data) throws IOException {
        Path parent = databaseFile.getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }

        mapper.writerFor(valueType).writeValue(databaseFile.toFile(), data);
    }

    public ArrayList<T> loadAll() throws IOException {
        ArrayList<T> results = new ArrayList<>();

        File folder = this.getFolder();

        if (folder == null) {
            return results;
        }

        if (!folder.exists()) {
            Files.createDirectories(folder.toPath());
        }

        File[] files = folder.listFiles();

        if (files == null) {
            return results;
        }

        for (File f : files) {
            if (f.isFile() && f.getName().endsWith(".json")) {
                T item = mapper.readValue(f, valueType);
                results.add(item);
            }
        }

        return results;
    }
}
