package com.zincoid.es;

import org.apache.http.HttpHost;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.text.Text;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.Aggregations;
import org.elasticsearch.search.aggregations.bucket.terms.Terms;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightBuilder;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightField;
import org.elasticsearch.search.sort.SortOrder;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Map;

public class EsDSLTests {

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
    void testSearch() throws IOException {
        SearchRequest request = new SearchRequest("message");
        request.source()
                .query(QueryBuilders.matchQuery("content", "message"))
                .from(0)
                .size(10)
                .sort("time", SortOrder.ASC)
                .highlighter(
                        new HighlightBuilder()
                                .field("content")
                                .preTags("<em>")
                                .postTags("</em>")
                )
                .aggregation(
                        AggregationBuilders.terms("name_aggs")
                                .field("name")
                                .size(10)
                );

        SearchResponse response = client.search(request, RequestOptions.DEFAULT);
        System.out.println(response);

        response.getHits().forEach(hit -> {
            System.out.println(hit.getSourceAsString());
            Map<String, HighlightField> hfs = hit.getHighlightFields();
            if (hfs.containsKey("content")) {
                Text highlight = hfs.get("content").getFragments()[0];
                System.out.println(highlight.string());
            }
        });

        Aggregations aggregations = response.getAggregations();
        Terms nameAggs = aggregations.get("name_aggs");
        nameAggs.getBuckets().forEach(bucket ->
                System.out.println(bucket.getKey() + " : " + bucket.getDocCount()));
    }
}
