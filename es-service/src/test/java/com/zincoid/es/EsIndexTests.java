package com.zincoid.es;

import org.apache.http.HttpHost;
import org.elasticsearch.action.admin.indices.delete.DeleteIndexRequest;
import org.elasticsearch.action.support.master.AcknowledgedResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.client.indices.CreateIndexRequest;
import org.elasticsearch.client.indices.CreateIndexResponse;
import org.elasticsearch.client.indices.GetIndexRequest;
import org.elasticsearch.common.xcontent.XContentType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class EsIndexTests {

    private static final String MAPPING_TEMPLATE;
    private RestHighLevelClient client;

    static {
        MAPPING_TEMPLATE = """
                {
                  "mappings": {
                    "properties": {
                      "mid": {
                        "type": "long"
                      },
                      "uid": {
                        "type": "long"
                      },
                      "name": {
                        "type": "keyword"
                      },
                      "content": {
                        "type": "text",
                        "analyzer": "ik_smart"
                      },
                      "images": {
                        "type": "keyword",
                        "index": false
                      },
                      "time": {
                        "type": "date"
                      }
                    }
                  }
                }
                """;
    }

    @BeforeEach
    void setUp() {
        client = new RestHighLevelClient(RestClient.builder(
                HttpHost.create("http://192.168.52.128:9200")
        ));
    }

    @AfterEach
    void tearDown() throws Exception {
        if (client != null)
            client.close();
    }

    @Test
    void testConnection() {
        System.out.println("Connection successful: " + client);
    }

    @Test
    void testCreateIndex() throws IOException {
        CreateIndexRequest request = new CreateIndexRequest("message");
        request.source(MAPPING_TEMPLATE, XContentType.JSON);
        CreateIndexResponse response = client.indices().create(request, RequestOptions.DEFAULT);
        System.out.println("Index created: " + response.isAcknowledged());
    }

    @Test
    void testDeleteIndex() throws IOException {
        DeleteIndexRequest request = new DeleteIndexRequest("message");
        AcknowledgedResponse response = client.indices().delete(request, RequestOptions.DEFAULT);
        System.out.println("Index deleted: " + response.isAcknowledged());
    }

    @Test
    void testExistsIndex() throws IOException {
        GetIndexRequest request = new GetIndexRequest("message");
        boolean exists = client.indices().exists(request, RequestOptions.DEFAULT);
        System.out.println("Index exists: " + exists);
    }
}
