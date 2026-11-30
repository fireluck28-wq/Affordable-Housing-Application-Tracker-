package housing.model;

/**
 * Base class for system users.
 */
public abstract class User {
    private String name;

    /**
     * Creates a user with the given name.
     *
     * @param name the user's name
     */
    public User(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * Returns the role label of this user.
     *
     * @return the role name
     */
    public abstract String getRole();
}