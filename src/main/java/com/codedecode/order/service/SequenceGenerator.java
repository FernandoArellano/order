package com.codedecode.order.service;

import com.codedecode.order.entity.Sequence;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import static org.springframework.data.mongodb.core.FindAndModifyOptions.options;
import static org.springframework.data.mongodb.core.query.Criteria.where;
import static org.springframework.data.mongodb.core.query.Query.query;

@Service
@RequiredArgsConstructor
public class SequenceGenerator {

    private final MongoOperations mongoOperations;

    public int generateNextOrderId(){
        Sequence counter = mongoOperations.findAndModify(
                query(where("_id").is("sequence")),
                new Update().inc("sequence", 1),
                options().returnNew(true).upsert(true),
                Sequence.class);
        return counter.getSequence();
    }

    //mongoOperations find and modify,
    //  find a document and modify it in a single atomic operation
    //query(where("_id").is("sequence")),
    //  specifies the query criteria, where method to specify the condition and is to specify the value
    //  of the _id field.  in this case it searches for a document with the _id equal to sequence
    //new Update().inc("sequence", 1)
    //  this part defines the update operation, the inc method increments the value of the sequence field
    //  by 1, it creates a update object and specifies the field to update and the increment value
    //options().returnNew(true).upsert(true)
    //  here the options for the find and modify operation are defined. the returnNew(true) option indicates
    //  that the modified document should be returned as the result. The upsert(true) option specifies
    //  that if the document matching the query is not found, a new document should be created

}
