package housing.service;

import housing.repository.ApplicationRepository;
import housing.model.HousingApplication;

import java.util.List;

/**
 * Application layer that coordinates submission and retrieval of applications.
 */
public class ApplicationService {
    private ApplicationRepository repository;
    private int counter = 0;

    /**
     * Creates the service backed by the given repository.
     *
     * @param repository the repository to persist applications
     */
    public ApplicationService(ApplicationRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("Repository must not be null");
        }
        this.repository = repository;
    }

    /**
     * Stores a new application and returns its generated id.
     *
     * @param application the application to submit
     * @return the generated application id
     */
    public String submitApplication(HousingApplication application) {
        if (application == null) {
            throw new IllegalArgumentException("Application must not be null");
        }
        counter++;
        String id = "APP-" + counter;
        repository.save(id, application);
        return id;
    }

    /**
     * Returns all submitted applications.
     *
     * @return the list of applications
     */
    public List<HousingApplication> getApplications() {
        return repository.loadAll();
    }
}