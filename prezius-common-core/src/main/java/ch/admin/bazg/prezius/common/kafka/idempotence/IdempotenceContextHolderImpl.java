package ch.admin.bazg.prezius.common.kafka.idempotence;

import org.springframework.stereotype.Component;

@Component
class IdempotenceContextHolderImpl implements IdempotenceContextHolder {

    private final ThreadLocal<String> idempotenceId = new ThreadLocal<>();

    public String getIdempotenceId() {
        return this.idempotenceId.get();
    }

    void setIdempotenceId(final String idempotenceId) {
        this.idempotenceId.set(idempotenceId);
    }

    void removeIdempotenceId() {
        this.idempotenceId.remove();
    }
}
