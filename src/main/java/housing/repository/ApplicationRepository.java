package housing.repository;

import housing.model.HousingApplication;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * In memory storage for applications.
 */
public class ApplicationRepository {
    private Map<String, HousingApplication> store = new HashMap<>();

    /**
     * Saves an application under the given id.
     *
     * @param id          the application id
     * @param application the application to save
     */
    public void save(String id, HousingApplication application) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id must not be blank");
        }
        if (application == null) {
            throw new IllegalArgumentException("Application must not be null");
        }
        store.put(id, application);
    }

    /**
     * Loads all stored applications.
     *
     * @return a list of all applications
     */
    public List<HousingApplication> loadAll() {
        return new ArrayList<>(store.values());
    }

    /**
     * Replaces the stored application with the same id.
     *
     * @param id          the application id
     * @param application the updated application
     */
    public void update(String id, HousingApplication application) {
        save(id, application);
    }
}
