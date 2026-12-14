package com.example.product.client;

import com.example.product.Product;
import com.example.product.ProductRequest;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductServiceGrpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/**
 * TODO: Connect to localhost:9090 using a ManagedChannel and generated stub(s).
 * Implement the unary calls, NOT_FOUND handling, a two-second deadline,
 * server-streaming consumption and graceful channel shutdown.
 */

public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        // TODO: Create ManagedChannel.
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress(HOST, PORT)
                .usePlaintext()
                .build();

        try {
            // TODO: Create generated blocking/asynchronous stub(s).
            ProductServiceGrpc.ProductServiceBlockingStub stub =
                    ProductServiceGrpc.newBlockingStub(channel);

            // TODO: Test GetProduct and GetAvailableProducts.
            int[] productIds = {1, 2, 3};

            for (int id : productIds) {
                ProductRequest request = ProductRequest.newBuilder()
                        .setProductId(id)
                        .build();

                Product product = stub.getProduct(request);
                System.out.println("Product: " + product);
                System.out.println("Rating: " + product.getRating());
                System.out.println("----------------------");
            }

            ProductListRequest listRequest =
                    ProductListRequest.newBuilder().build();

            ProductListResponse response =
                    stub.getAvailableProducts(listRequest);

            System.out.println("Available Products:");

            for (Product product : response.getProductsList()) {
                System.out.println(product);
                System.out.println("Rating: " + product.getRating());
                System.out.println("----------------------");
            }

            // TODO: Test NOT_FOUND and withDeadlineAfter(2, TimeUnit.SECONDS).
            try {
                ProductRequest invalidRequest = ProductRequest.newBuilder()
                        .setProductId(999)
                        .build();

                stub.getProduct(invalidRequest);

            } catch (StatusRuntimeException e) {
                System.out.println("NOT_FOUND test: " + e.getStatus());
            }

            try {
                stub.withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getProduct(
                                ProductRequest.newBuilder()
                                        .setProductId(7)
                                        .build()
                        );

            } catch (StatusRuntimeException e) {
                System.out.println("Deadline test: " + e.getStatus());
            }
            // TODO: Test Protobuf serialization and deserialization.
            ProductRequest serializationRequest = ProductRequest.newBuilder()
                    .setProductId(150)
                    .build();

            byte[] data = serializationRequest.toByteArray();

            System.out.print("Serialized data: ");
            for (byte value : data) {
                System.out.printf("%02X ", value & 0xFF);
            }
            System.out.println();

            try {
                ProductRequest decodedRequest = ProductRequest.parseFrom(data);
                System.out.println("Decoded Product ID: " + decodedRequest.getProductId());
            } catch (com.google.protobuf.InvalidProtocolBufferException e) {
                e.printStackTrace();
            }
            // TODO: Consume StreamProducts and display products as they arrive.
            Iterator<Product> products = stub.streamProducts(listRequest);

            System.out.println("Streaming Products:");

            while (products.hasNext()) {
                Product product = products.next();

                System.out.println(product);
                System.out.println("Rating: " + product.getRating());
                System.out.println("----------------------");
            }


        } finally {
            // TODO: Shut down the channel in a finally block.
            channel.shutdown();
            channel.awaitTermination(5, TimeUnit.SECONDS);
        }
    }
}