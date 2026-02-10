package com.myorg;

import software.amazon.awscdk.App;
import software.amazon.awscdk.Environment;
import software.amazon.awscdk.StackProps;

import java.util.ArrayList;
import java.util.Arrays;

public class AwsInfraApp {
    public static void main(final String[] args) {
        App app = new App();
        VpcStack vpc = new VpcStack(app, "Vpc");
        ClusterStack cluster = new ClusterStack(app, "Cluster", vpc.getVpc());
        cluster.addDependency(vpc);

        AwsServiceStack serviceStack = new AwsServiceStack(app, "Service", cluster.getCluster());
        serviceStack.addDependency(cluster);
        app.synth();
    }
}

