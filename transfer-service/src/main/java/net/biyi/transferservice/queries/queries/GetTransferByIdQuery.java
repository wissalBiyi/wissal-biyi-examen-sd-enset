
package net.biyi.transferservice.queries.queries;

public class GetTransferByIdQuery {

    private String id;

    public GetTransferByIdQuery() {
    }

    public GetTransferByIdQuery(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
