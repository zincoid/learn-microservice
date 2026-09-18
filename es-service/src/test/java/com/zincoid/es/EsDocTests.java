package com.zincoid.es;

import cn.hutool.json.JSONUtil;
import com.zincoid.es.domain.po.MessageDoc;
import org.apache.http.HttpHost;
import org.elasticsearch.action.bulk.BulkRequest;
import org.elasticsearch.action.bulk.BulkResponse;
import org.elasticsearch.action.delete.DeleteRequest;
import org.elasticsearch.action.delete.DeleteResponse;
import org.elasticsearch.action.get.GetRequest;
import org.elasticsearch.action.get.GetResponse;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.index.IndexResponse;
import org.elasticsearch.action.update.UpdateRequest;
import org.elasticsearch.action.update.UpdateResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.xcontent.XContentType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class EsDocTests {

    private RestHighLevelClient client;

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
    void testIndexDoc() throws IOException {
        MessageDoc doc = MessageDoc.temp(1);
        IndexRequest request = new IndexRequest("message").id(doc.getId());
        request.source(JSONUtil.toJsonStr(doc), XContentType.JSON);
        IndexResponse response = client.index(request, RequestOptions.DEFAULT);
        System.out.println(response);
    }

    @Test
    void testGetDoc() throws IOException {
        GetRequest request = new GetRequest("message", "1");
        GetResponse response = client.get(request, RequestOptions.DEFAULT);
        System.out.println(response);
        MessageDoc doc = JSONUtil.toBean(response.getSourceAsString(), MessageDoc.class);
        System.out.println(doc);
    }

    @Test
    void testDeleteDoc() throws IOException {
        DeleteRequest request = new DeleteRequest("message", "1");
        DeleteResponse response = client.delete(request, RequestOptions.DEFAULT);
        System.out.println(response);
    }

    @Test
    void testUpdateDoc() throws IOException {
        UpdateRequest request = new UpdateRequest("message", "1");
        request.doc(
                "name", "Mizuki",
                "content", "This is a update"
        );
        UpdateResponse response = client.update(request, RequestOptions.DEFAULT);
        System.out.println(response);
    }

    @Test
    void testBulkDoc() throws IOException {
        BulkRequest request = new BulkRequest();
        request.add(new IndexRequest("message").id("1").source(JSONUtil.toJsonStr(MessageDoc.temp(1)), XContentType.JSON));
        request.add(new IndexRequest("message").id("2").source(JSONUtil.toJsonStr(MessageDoc.temp(2)), XContentType.JSON));
        request.add(new IndexRequest("message").id("3").source(JSONUtil.toJsonStr(MessageDoc.temp(3)), XContentType.JSON));
        request.add(new IndexRequest("message").id("4").source(JSONUtil.toJsonStr(MessageDoc.temp(4)), XContentType.JSON));
        request.add(new IndexRequest("message").id("5").source(JSONUtil.toJsonStr(MessageDoc.temp(5)), XContentType.JSON));
        request.add(new UpdateRequest("message", "1").doc("name", "Mizuki"));
        request.add(new DeleteRequest("message", "2"));
        BulkResponse response = client.bulk(request, RequestOptions.DEFAULT);
        System.out.println(response);
    }
}
