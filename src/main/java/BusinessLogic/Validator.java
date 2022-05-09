package BusinessLogic;

public interface Validator<T> {

    void validate(T t) throws Exception;
}
