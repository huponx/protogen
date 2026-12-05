package integration.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * IntegrationService links the accounts of a user at a provider (electricity, water, internet...), pulls their data on a
 * schedule and keeps it as normalized records that every app may read: the bill app imports invoices, a usage app
 * charts the consumption.
 * A provider is data (its `spec`, edited by an administrator); a connection is the account of a user at a provider in a
 * workspace; a dataset is one stream of a provider with a `kind` (invoice | usage) and its own schedule; a record is one
 * normalized row, unique per (connection, dataset, external_key).
 * Credentials are write-only: no call returns them, only `has_credentials`.
 * Connection status: active | paused | error | action_required.
 * Errors carry a stable `reason` and params.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: integration/v1/integration.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class IntegrationServiceGrpc {

  private IntegrationServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "integration.v1.IntegrationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.ListProvidersRequest,
      integration.v1.Integration.ListProvidersResponse> getListProvidersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListProviders",
      requestType = integration.v1.Integration.ListProvidersRequest.class,
      responseType = integration.v1.Integration.ListProvidersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.ListProvidersRequest,
      integration.v1.Integration.ListProvidersResponse> getListProvidersMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.ListProvidersRequest, integration.v1.Integration.ListProvidersResponse> getListProvidersMethod;
    if ((getListProvidersMethod = IntegrationServiceGrpc.getListProvidersMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getListProvidersMethod = IntegrationServiceGrpc.getListProvidersMethod) == null) {
          IntegrationServiceGrpc.getListProvidersMethod = getListProvidersMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.ListProvidersRequest, integration.v1.Integration.ListProvidersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListProviders"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.ListProvidersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.ListProvidersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("ListProviders"))
              .build();
        }
      }
    }
    return getListProvidersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.CreateConnectionRequest,
      integration.v1.Integration.CreateConnectionResponse> getCreateConnectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateConnection",
      requestType = integration.v1.Integration.CreateConnectionRequest.class,
      responseType = integration.v1.Integration.CreateConnectionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.CreateConnectionRequest,
      integration.v1.Integration.CreateConnectionResponse> getCreateConnectionMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.CreateConnectionRequest, integration.v1.Integration.CreateConnectionResponse> getCreateConnectionMethod;
    if ((getCreateConnectionMethod = IntegrationServiceGrpc.getCreateConnectionMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getCreateConnectionMethod = IntegrationServiceGrpc.getCreateConnectionMethod) == null) {
          IntegrationServiceGrpc.getCreateConnectionMethod = getCreateConnectionMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.CreateConnectionRequest, integration.v1.Integration.CreateConnectionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateConnection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.CreateConnectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.CreateConnectionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("CreateConnection"))
              .build();
        }
      }
    }
    return getCreateConnectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.UpdateConnectionRequest,
      integration.v1.Integration.UpdateConnectionResponse> getUpdateConnectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateConnection",
      requestType = integration.v1.Integration.UpdateConnectionRequest.class,
      responseType = integration.v1.Integration.UpdateConnectionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.UpdateConnectionRequest,
      integration.v1.Integration.UpdateConnectionResponse> getUpdateConnectionMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.UpdateConnectionRequest, integration.v1.Integration.UpdateConnectionResponse> getUpdateConnectionMethod;
    if ((getUpdateConnectionMethod = IntegrationServiceGrpc.getUpdateConnectionMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getUpdateConnectionMethod = IntegrationServiceGrpc.getUpdateConnectionMethod) == null) {
          IntegrationServiceGrpc.getUpdateConnectionMethod = getUpdateConnectionMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.UpdateConnectionRequest, integration.v1.Integration.UpdateConnectionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateConnection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.UpdateConnectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.UpdateConnectionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("UpdateConnection"))
              .build();
        }
      }
    }
    return getUpdateConnectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.DeleteConnectionRequest,
      integration.v1.Integration.DeleteConnectionResponse> getDeleteConnectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteConnection",
      requestType = integration.v1.Integration.DeleteConnectionRequest.class,
      responseType = integration.v1.Integration.DeleteConnectionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.DeleteConnectionRequest,
      integration.v1.Integration.DeleteConnectionResponse> getDeleteConnectionMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.DeleteConnectionRequest, integration.v1.Integration.DeleteConnectionResponse> getDeleteConnectionMethod;
    if ((getDeleteConnectionMethod = IntegrationServiceGrpc.getDeleteConnectionMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getDeleteConnectionMethod = IntegrationServiceGrpc.getDeleteConnectionMethod) == null) {
          IntegrationServiceGrpc.getDeleteConnectionMethod = getDeleteConnectionMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.DeleteConnectionRequest, integration.v1.Integration.DeleteConnectionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteConnection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.DeleteConnectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.DeleteConnectionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("DeleteConnection"))
              .build();
        }
      }
    }
    return getDeleteConnectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.ListConnectionsRequest,
      integration.v1.Integration.ListConnectionsResponse> getListConnectionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListConnections",
      requestType = integration.v1.Integration.ListConnectionsRequest.class,
      responseType = integration.v1.Integration.ListConnectionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.ListConnectionsRequest,
      integration.v1.Integration.ListConnectionsResponse> getListConnectionsMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.ListConnectionsRequest, integration.v1.Integration.ListConnectionsResponse> getListConnectionsMethod;
    if ((getListConnectionsMethod = IntegrationServiceGrpc.getListConnectionsMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getListConnectionsMethod = IntegrationServiceGrpc.getListConnectionsMethod) == null) {
          IntegrationServiceGrpc.getListConnectionsMethod = getListConnectionsMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.ListConnectionsRequest, integration.v1.Integration.ListConnectionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListConnections"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.ListConnectionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.ListConnectionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("ListConnections"))
              .build();
        }
      }
    }
    return getListConnectionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.SyncConnectionRequest,
      integration.v1.Integration.SyncConnectionResponse> getSyncConnectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SyncConnection",
      requestType = integration.v1.Integration.SyncConnectionRequest.class,
      responseType = integration.v1.Integration.SyncConnectionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.SyncConnectionRequest,
      integration.v1.Integration.SyncConnectionResponse> getSyncConnectionMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.SyncConnectionRequest, integration.v1.Integration.SyncConnectionResponse> getSyncConnectionMethod;
    if ((getSyncConnectionMethod = IntegrationServiceGrpc.getSyncConnectionMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getSyncConnectionMethod = IntegrationServiceGrpc.getSyncConnectionMethod) == null) {
          IntegrationServiceGrpc.getSyncConnectionMethod = getSyncConnectionMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.SyncConnectionRequest, integration.v1.Integration.SyncConnectionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SyncConnection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.SyncConnectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.SyncConnectionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("SyncConnection"))
              .build();
        }
      }
    }
    return getSyncConnectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.ResumeConnectionRequest,
      integration.v1.Integration.ResumeConnectionResponse> getResumeConnectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResumeConnection",
      requestType = integration.v1.Integration.ResumeConnectionRequest.class,
      responseType = integration.v1.Integration.ResumeConnectionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.ResumeConnectionRequest,
      integration.v1.Integration.ResumeConnectionResponse> getResumeConnectionMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.ResumeConnectionRequest, integration.v1.Integration.ResumeConnectionResponse> getResumeConnectionMethod;
    if ((getResumeConnectionMethod = IntegrationServiceGrpc.getResumeConnectionMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getResumeConnectionMethod = IntegrationServiceGrpc.getResumeConnectionMethod) == null) {
          IntegrationServiceGrpc.getResumeConnectionMethod = getResumeConnectionMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.ResumeConnectionRequest, integration.v1.Integration.ResumeConnectionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResumeConnection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.ResumeConnectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.ResumeConnectionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("ResumeConnection"))
              .build();
        }
      }
    }
    return getResumeConnectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.ListRecordsRequest,
      integration.v1.Integration.ListRecordsResponse> getListRecordsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRecords",
      requestType = integration.v1.Integration.ListRecordsRequest.class,
      responseType = integration.v1.Integration.ListRecordsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.ListRecordsRequest,
      integration.v1.Integration.ListRecordsResponse> getListRecordsMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.ListRecordsRequest, integration.v1.Integration.ListRecordsResponse> getListRecordsMethod;
    if ((getListRecordsMethod = IntegrationServiceGrpc.getListRecordsMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getListRecordsMethod = IntegrationServiceGrpc.getListRecordsMethod) == null) {
          IntegrationServiceGrpc.getListRecordsMethod = getListRecordsMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.ListRecordsRequest, integration.v1.Integration.ListRecordsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRecords"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.ListRecordsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.ListRecordsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("ListRecords"))
              .build();
        }
      }
    }
    return getListRecordsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.StreamEventsRequest,
      integration.v1.Integration.StreamEventsResponse> getStreamEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamEvents",
      requestType = integration.v1.Integration.StreamEventsRequest.class,
      responseType = integration.v1.Integration.StreamEventsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.StreamEventsRequest,
      integration.v1.Integration.StreamEventsResponse> getStreamEventsMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.StreamEventsRequest, integration.v1.Integration.StreamEventsResponse> getStreamEventsMethod;
    if ((getStreamEventsMethod = IntegrationServiceGrpc.getStreamEventsMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getStreamEventsMethod = IntegrationServiceGrpc.getStreamEventsMethod) == null) {
          IntegrationServiceGrpc.getStreamEventsMethod = getStreamEventsMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.StreamEventsRequest, integration.v1.Integration.StreamEventsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.StreamEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.StreamEventsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("StreamEvents"))
              .build();
        }
      }
    }
    return getStreamEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.AdminListProvidersRequest,
      integration.v1.Integration.AdminListProvidersResponse> getAdminListProvidersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AdminListProviders",
      requestType = integration.v1.Integration.AdminListProvidersRequest.class,
      responseType = integration.v1.Integration.AdminListProvidersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.AdminListProvidersRequest,
      integration.v1.Integration.AdminListProvidersResponse> getAdminListProvidersMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.AdminListProvidersRequest, integration.v1.Integration.AdminListProvidersResponse> getAdminListProvidersMethod;
    if ((getAdminListProvidersMethod = IntegrationServiceGrpc.getAdminListProvidersMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getAdminListProvidersMethod = IntegrationServiceGrpc.getAdminListProvidersMethod) == null) {
          IntegrationServiceGrpc.getAdminListProvidersMethod = getAdminListProvidersMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.AdminListProvidersRequest, integration.v1.Integration.AdminListProvidersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AdminListProviders"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.AdminListProvidersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.AdminListProvidersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("AdminListProviders"))
              .build();
        }
      }
    }
    return getAdminListProvidersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.AdminGetProviderRequest,
      integration.v1.Integration.AdminGetProviderResponse> getAdminGetProviderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AdminGetProvider",
      requestType = integration.v1.Integration.AdminGetProviderRequest.class,
      responseType = integration.v1.Integration.AdminGetProviderResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.AdminGetProviderRequest,
      integration.v1.Integration.AdminGetProviderResponse> getAdminGetProviderMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.AdminGetProviderRequest, integration.v1.Integration.AdminGetProviderResponse> getAdminGetProviderMethod;
    if ((getAdminGetProviderMethod = IntegrationServiceGrpc.getAdminGetProviderMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getAdminGetProviderMethod = IntegrationServiceGrpc.getAdminGetProviderMethod) == null) {
          IntegrationServiceGrpc.getAdminGetProviderMethod = getAdminGetProviderMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.AdminGetProviderRequest, integration.v1.Integration.AdminGetProviderResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AdminGetProvider"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.AdminGetProviderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.AdminGetProviderResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("AdminGetProvider"))
              .build();
        }
      }
    }
    return getAdminGetProviderMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.AdminPutProviderRequest,
      integration.v1.Integration.AdminPutProviderResponse> getAdminPutProviderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AdminPutProvider",
      requestType = integration.v1.Integration.AdminPutProviderRequest.class,
      responseType = integration.v1.Integration.AdminPutProviderResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.AdminPutProviderRequest,
      integration.v1.Integration.AdminPutProviderResponse> getAdminPutProviderMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.AdminPutProviderRequest, integration.v1.Integration.AdminPutProviderResponse> getAdminPutProviderMethod;
    if ((getAdminPutProviderMethod = IntegrationServiceGrpc.getAdminPutProviderMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getAdminPutProviderMethod = IntegrationServiceGrpc.getAdminPutProviderMethod) == null) {
          IntegrationServiceGrpc.getAdminPutProviderMethod = getAdminPutProviderMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.AdminPutProviderRequest, integration.v1.Integration.AdminPutProviderResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AdminPutProvider"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.AdminPutProviderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.AdminPutProviderResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("AdminPutProvider"))
              .build();
        }
      }
    }
    return getAdminPutProviderMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.AdminTestProviderRequest,
      integration.v1.Integration.AdminTestProviderResponse> getAdminTestProviderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AdminTestProvider",
      requestType = integration.v1.Integration.AdminTestProviderRequest.class,
      responseType = integration.v1.Integration.AdminTestProviderResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.AdminTestProviderRequest,
      integration.v1.Integration.AdminTestProviderResponse> getAdminTestProviderMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.AdminTestProviderRequest, integration.v1.Integration.AdminTestProviderResponse> getAdminTestProviderMethod;
    if ((getAdminTestProviderMethod = IntegrationServiceGrpc.getAdminTestProviderMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getAdminTestProviderMethod = IntegrationServiceGrpc.getAdminTestProviderMethod) == null) {
          IntegrationServiceGrpc.getAdminTestProviderMethod = getAdminTestProviderMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.AdminTestProviderRequest, integration.v1.Integration.AdminTestProviderResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AdminTestProvider"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.AdminTestProviderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.AdminTestProviderResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("AdminTestProvider"))
              .build();
        }
      }
    }
    return getAdminTestProviderMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.AdminValidateSpecRequest,
      integration.v1.Integration.AdminValidateSpecResponse> getAdminValidateSpecMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AdminValidateSpec",
      requestType = integration.v1.Integration.AdminValidateSpecRequest.class,
      responseType = integration.v1.Integration.AdminValidateSpecResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.AdminValidateSpecRequest,
      integration.v1.Integration.AdminValidateSpecResponse> getAdminValidateSpecMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.AdminValidateSpecRequest, integration.v1.Integration.AdminValidateSpecResponse> getAdminValidateSpecMethod;
    if ((getAdminValidateSpecMethod = IntegrationServiceGrpc.getAdminValidateSpecMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getAdminValidateSpecMethod = IntegrationServiceGrpc.getAdminValidateSpecMethod) == null) {
          IntegrationServiceGrpc.getAdminValidateSpecMethod = getAdminValidateSpecMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.AdminValidateSpecRequest, integration.v1.Integration.AdminValidateSpecResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AdminValidateSpec"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.AdminValidateSpecRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.AdminValidateSpecResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("AdminValidateSpec"))
              .build();
        }
      }
    }
    return getAdminValidateSpecMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.ListChangesRequest,
      integration.v1.Integration.ListChangesResponse> getListChangesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListChanges",
      requestType = integration.v1.Integration.ListChangesRequest.class,
      responseType = integration.v1.Integration.ListChangesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.ListChangesRequest,
      integration.v1.Integration.ListChangesResponse> getListChangesMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.ListChangesRequest, integration.v1.Integration.ListChangesResponse> getListChangesMethod;
    if ((getListChangesMethod = IntegrationServiceGrpc.getListChangesMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getListChangesMethod = IntegrationServiceGrpc.getListChangesMethod) == null) {
          IntegrationServiceGrpc.getListChangesMethod = getListChangesMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.ListChangesRequest, integration.v1.Integration.ListChangesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListChanges"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.ListChangesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.ListChangesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("ListChanges"))
              .build();
        }
      }
    }
    return getListChangesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.GetRecordsRequest,
      integration.v1.Integration.GetRecordsResponse> getGetRecordsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRecords",
      requestType = integration.v1.Integration.GetRecordsRequest.class,
      responseType = integration.v1.Integration.GetRecordsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.GetRecordsRequest,
      integration.v1.Integration.GetRecordsResponse> getGetRecordsMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.GetRecordsRequest, integration.v1.Integration.GetRecordsResponse> getGetRecordsMethod;
    if ((getGetRecordsMethod = IntegrationServiceGrpc.getGetRecordsMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getGetRecordsMethod = IntegrationServiceGrpc.getGetRecordsMethod) == null) {
          IntegrationServiceGrpc.getGetRecordsMethod = getGetRecordsMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.GetRecordsRequest, integration.v1.Integration.GetRecordsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRecords"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.GetRecordsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.GetRecordsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("GetRecords"))
              .build();
        }
      }
    }
    return getGetRecordsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<integration.v1.Integration.ResetWorkspaceDataRequest,
      integration.v1.Integration.ResetWorkspaceDataResponse> getResetWorkspaceDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResetWorkspaceData",
      requestType = integration.v1.Integration.ResetWorkspaceDataRequest.class,
      responseType = integration.v1.Integration.ResetWorkspaceDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<integration.v1.Integration.ResetWorkspaceDataRequest,
      integration.v1.Integration.ResetWorkspaceDataResponse> getResetWorkspaceDataMethod() {
    io.grpc.MethodDescriptor<integration.v1.Integration.ResetWorkspaceDataRequest, integration.v1.Integration.ResetWorkspaceDataResponse> getResetWorkspaceDataMethod;
    if ((getResetWorkspaceDataMethod = IntegrationServiceGrpc.getResetWorkspaceDataMethod) == null) {
      synchronized (IntegrationServiceGrpc.class) {
        if ((getResetWorkspaceDataMethod = IntegrationServiceGrpc.getResetWorkspaceDataMethod) == null) {
          IntegrationServiceGrpc.getResetWorkspaceDataMethod = getResetWorkspaceDataMethod =
              io.grpc.MethodDescriptor.<integration.v1.Integration.ResetWorkspaceDataRequest, integration.v1.Integration.ResetWorkspaceDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResetWorkspaceData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.ResetWorkspaceDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  integration.v1.Integration.ResetWorkspaceDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IntegrationServiceMethodDescriptorSupplier("ResetWorkspaceData"))
              .build();
        }
      }
    }
    return getResetWorkspaceDataMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static IntegrationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<IntegrationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<IntegrationServiceStub>() {
        @java.lang.Override
        public IntegrationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new IntegrationServiceStub(channel, callOptions);
        }
      };
    return IntegrationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static IntegrationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<IntegrationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<IntegrationServiceBlockingStub>() {
        @java.lang.Override
        public IntegrationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new IntegrationServiceBlockingStub(channel, callOptions);
        }
      };
    return IntegrationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static IntegrationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<IntegrationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<IntegrationServiceFutureStub>() {
        @java.lang.Override
        public IntegrationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new IntegrationServiceFutureStub(channel, callOptions);
        }
      };
    return IntegrationServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * IntegrationService links the accounts of a user at a provider (electricity, water, internet...), pulls their data on a
   * schedule and keeps it as normalized records that every app may read: the bill app imports invoices, a usage app
   * charts the consumption.
   * A provider is data (its `spec`, edited by an administrator); a connection is the account of a user at a provider in a
   * workspace; a dataset is one stream of a provider with a `kind` (invoice | usage) and its own schedule; a record is one
   * normalized row, unique per (connection, dataset, external_key).
   * Credentials are write-only: no call returns them, only `has_credentials`.
   * Connection status: active | paused | error | action_required.
   * Errors carry a stable `reason` and params.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * ListProviders: The enabled providers with the form fields of the credentials (never the spec). Permission: integration:connection:use.
     * </pre>
     */
    default void listProviders(integration.v1.Integration.ListProvidersRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.ListProvidersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListProvidersMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateConnection: Links an account (the credentials are sealed at once and never returned). Permission: integration:connection:use.
     * </pre>
     */
    default void createConnection(integration.v1.Integration.CreateConnectionRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.CreateConnectionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateConnectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateConnection: Changes the label, the credentials (overwritten), the consumers and their settings, or pauses/resumes. Permission: integration:connection:use.
     * </pre>
     */
    default void updateConnection(integration.v1.Integration.UpdateConnectionRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.UpdateConnectionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateConnectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteConnection: Deletes the connection with its credentials, records and changes; the sync stops. Permission: integration:connection:use.
     * </pre>
     */
    default void deleteConnection(integration.v1.Integration.DeleteConnectionRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.DeleteConnectionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteConnectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListConnections: The connections of a workspace. Permission: integration:connection:use.
     * </pre>
     */
    default void listConnections(integration.v1.Integration.ListConnectionsRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.ListConnectionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListConnectionsMethod(), responseObserver);
    }

    /**
     * <pre>
     * SyncConnection: Schedules every dataset of the connection for the next worker run (rate limited). Permission: integration:connection:use.
     * </pre>
     */
    default void syncConnection(integration.v1.Integration.SyncConnectionRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.SyncConnectionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSyncConnectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * ResumeConnection: Answers the code (OTP, captcha) a login asked for: the service sends it to the provider and, when it is accepted, the connection is active again with a session it keeps sealed. A refused code is an answer (ok=false), not an error. Permission: integration:connection:use.
     * </pre>
     */
    default void resumeConnection(integration.v1.Integration.ResumeConnectionRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.ResumeConnectionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResumeConnectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListRecords: The records of a connection by kind, optionally within [from, to] (YYYY-MM-DD, on occurred_at). Permission: integration:connection:use.
     * </pre>
     */
    default void listRecords(integration.v1.Integration.ListRecordsRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.ListRecordsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRecordsMethod(), responseObserver);
    }

    /**
     * <pre>
     * StreamEvents: The realtime channel of the connections of the caller in a workspace: `ready` first, then an event whenever one of their connections changes (a sync finished or failed, an edit made on another device) and a heartbeat every 25 seconds. No data travels: the client reads again. Permission: integration:connection:use.
     * </pre>
     */
    default void streamEvents(integration.v1.Integration.StreamEventsRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.StreamEventsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * AdminListProviders: Every provider, enabled or not, without the spec. Permission: integration:provider:admin.
     * </pre>
     */
    default void adminListProviders(integration.v1.Integration.AdminListProvidersRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.AdminListProvidersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAdminListProvidersMethod(), responseObserver);
    }

    /**
     * <pre>
     * AdminGetProvider: One provider with its spec and the history of the versions. Permission: integration:provider:admin.
     * </pre>
     */
    default void adminGetProvider(integration.v1.Integration.AdminGetProviderRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.AdminGetProviderResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAdminGetProviderMethod(), responseObserver);
    }

    /**
     * <pre>
     * AdminPutProvider: Creates or replaces a provider; a changed spec raises spec_version and enabling needs the spec to have passed the test. Permission: integration:provider:admin.
     * </pre>
     */
    default void adminPutProvider(integration.v1.Integration.AdminPutProviderRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.AdminPutProviderResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAdminPutProviderMethod(), responseObserver);
    }

    /**
     * <pre>
     * AdminTestProvider: Runs a spec with credentials that exist only in this request; returns the masked trace and up to three mapped records. Permission: integration:provider:admin.
     * </pre>
     */
    default void adminTestProvider(integration.v1.Integration.AdminTestProviderRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.AdminTestProviderResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAdminTestProviderMethod(), responseObserver);
    }

    /**
     * <pre>
     * AdminValidateSpec: Checks a spec without saving or calling anything: the answer says what is wrong and where. Permission: integration:provider:admin.
     * </pre>
     */
    default void adminValidateSpec(integration.v1.Integration.AdminValidateSpecRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.AdminValidateSpecResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAdminValidateSpecMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListChanges: The change log of the connections that opted in to the calling app, in id order after after_id. Internal (no gateway route). Permission: integration:record:read.
     * </pre>
     */
    default void listChanges(integration.v1.Integration.ListChangesRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.ListChangesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListChangesMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetRecords: The current state of records by id, only those of connections that opted in to the calling app. Internal. Permission: integration:record:read.
     * </pre>
     */
    default void getRecords(integration.v1.Integration.GetRecordsRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.GetRecordsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRecordsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ResetWorkspaceData: Deletes every connection (and with it its secrets, sync state and records) and the change log of a personal workspace. Internal (no gateway route): called by the workspace service. Idempotent. Permission: integration:workspace:reset.
     * </pre>
     */
    default void resetWorkspaceData(integration.v1.Integration.ResetWorkspaceDataRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.ResetWorkspaceDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResetWorkspaceDataMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service IntegrationService.
   * <pre>
   * IntegrationService links the accounts of a user at a provider (electricity, water, internet...), pulls their data on a
   * schedule and keeps it as normalized records that every app may read: the bill app imports invoices, a usage app
   * charts the consumption.
   * A provider is data (its `spec`, edited by an administrator); a connection is the account of a user at a provider in a
   * workspace; a dataset is one stream of a provider with a `kind` (invoice | usage) and its own schedule; a record is one
   * normalized row, unique per (connection, dataset, external_key).
   * Credentials are write-only: no call returns them, only `has_credentials`.
   * Connection status: active | paused | error | action_required.
   * Errors carry a stable `reason` and params.
   * </pre>
   */
  public static abstract class IntegrationServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return IntegrationServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service IntegrationService.
   * <pre>
   * IntegrationService links the accounts of a user at a provider (electricity, water, internet...), pulls their data on a
   * schedule and keeps it as normalized records that every app may read: the bill app imports invoices, a usage app
   * charts the consumption.
   * A provider is data (its `spec`, edited by an administrator); a connection is the account of a user at a provider in a
   * workspace; a dataset is one stream of a provider with a `kind` (invoice | usage) and its own schedule; a record is one
   * normalized row, unique per (connection, dataset, external_key).
   * Credentials are write-only: no call returns them, only `has_credentials`.
   * Connection status: active | paused | error | action_required.
   * Errors carry a stable `reason` and params.
   * </pre>
   */
  public static final class IntegrationServiceStub
      extends io.grpc.stub.AbstractAsyncStub<IntegrationServiceStub> {
    private IntegrationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected IntegrationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new IntegrationServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListProviders: The enabled providers with the form fields of the credentials (never the spec). Permission: integration:connection:use.
     * </pre>
     */
    public void listProviders(integration.v1.Integration.ListProvidersRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.ListProvidersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListProvidersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateConnection: Links an account (the credentials are sealed at once and never returned). Permission: integration:connection:use.
     * </pre>
     */
    public void createConnection(integration.v1.Integration.CreateConnectionRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.CreateConnectionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateConnectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateConnection: Changes the label, the credentials (overwritten), the consumers and their settings, or pauses/resumes. Permission: integration:connection:use.
     * </pre>
     */
    public void updateConnection(integration.v1.Integration.UpdateConnectionRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.UpdateConnectionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateConnectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteConnection: Deletes the connection with its credentials, records and changes; the sync stops. Permission: integration:connection:use.
     * </pre>
     */
    public void deleteConnection(integration.v1.Integration.DeleteConnectionRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.DeleteConnectionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteConnectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListConnections: The connections of a workspace. Permission: integration:connection:use.
     * </pre>
     */
    public void listConnections(integration.v1.Integration.ListConnectionsRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.ListConnectionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListConnectionsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SyncConnection: Schedules every dataset of the connection for the next worker run (rate limited). Permission: integration:connection:use.
     * </pre>
     */
    public void syncConnection(integration.v1.Integration.SyncConnectionRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.SyncConnectionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSyncConnectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ResumeConnection: Answers the code (OTP, captcha) a login asked for: the service sends it to the provider and, when it is accepted, the connection is active again with a session it keeps sealed. A refused code is an answer (ok=false), not an error. Permission: integration:connection:use.
     * </pre>
     */
    public void resumeConnection(integration.v1.Integration.ResumeConnectionRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.ResumeConnectionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResumeConnectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListRecords: The records of a connection by kind, optionally within [from, to] (YYYY-MM-DD, on occurred_at). Permission: integration:connection:use.
     * </pre>
     */
    public void listRecords(integration.v1.Integration.ListRecordsRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.ListRecordsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRecordsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * StreamEvents: The realtime channel of the connections of the caller in a workspace: `ready` first, then an event whenever one of their connections changes (a sync finished or failed, an edit made on another device) and a heartbeat every 25 seconds. No data travels: the client reads again. Permission: integration:connection:use.
     * </pre>
     */
    public void streamEvents(integration.v1.Integration.StreamEventsRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.StreamEventsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AdminListProviders: Every provider, enabled or not, without the spec. Permission: integration:provider:admin.
     * </pre>
     */
    public void adminListProviders(integration.v1.Integration.AdminListProvidersRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.AdminListProvidersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAdminListProvidersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AdminGetProvider: One provider with its spec and the history of the versions. Permission: integration:provider:admin.
     * </pre>
     */
    public void adminGetProvider(integration.v1.Integration.AdminGetProviderRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.AdminGetProviderResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAdminGetProviderMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AdminPutProvider: Creates or replaces a provider; a changed spec raises spec_version and enabling needs the spec to have passed the test. Permission: integration:provider:admin.
     * </pre>
     */
    public void adminPutProvider(integration.v1.Integration.AdminPutProviderRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.AdminPutProviderResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAdminPutProviderMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AdminTestProvider: Runs a spec with credentials that exist only in this request; returns the masked trace and up to three mapped records. Permission: integration:provider:admin.
     * </pre>
     */
    public void adminTestProvider(integration.v1.Integration.AdminTestProviderRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.AdminTestProviderResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAdminTestProviderMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AdminValidateSpec: Checks a spec without saving or calling anything: the answer says what is wrong and where. Permission: integration:provider:admin.
     * </pre>
     */
    public void adminValidateSpec(integration.v1.Integration.AdminValidateSpecRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.AdminValidateSpecResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAdminValidateSpecMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListChanges: The change log of the connections that opted in to the calling app, in id order after after_id. Internal (no gateway route). Permission: integration:record:read.
     * </pre>
     */
    public void listChanges(integration.v1.Integration.ListChangesRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.ListChangesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListChangesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetRecords: The current state of records by id, only those of connections that opted in to the calling app. Internal. Permission: integration:record:read.
     * </pre>
     */
    public void getRecords(integration.v1.Integration.GetRecordsRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.GetRecordsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRecordsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ResetWorkspaceData: Deletes every connection (and with it its secrets, sync state and records) and the change log of a personal workspace. Internal (no gateway route): called by the workspace service. Idempotent. Permission: integration:workspace:reset.
     * </pre>
     */
    public void resetWorkspaceData(integration.v1.Integration.ResetWorkspaceDataRequest request,
        io.grpc.stub.StreamObserver<integration.v1.Integration.ResetWorkspaceDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResetWorkspaceDataMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service IntegrationService.
   * <pre>
   * IntegrationService links the accounts of a user at a provider (electricity, water, internet...), pulls their data on a
   * schedule and keeps it as normalized records that every app may read: the bill app imports invoices, a usage app
   * charts the consumption.
   * A provider is data (its `spec`, edited by an administrator); a connection is the account of a user at a provider in a
   * workspace; a dataset is one stream of a provider with a `kind` (invoice | usage) and its own schedule; a record is one
   * normalized row, unique per (connection, dataset, external_key).
   * Credentials are write-only: no call returns them, only `has_credentials`.
   * Connection status: active | paused | error | action_required.
   * Errors carry a stable `reason` and params.
   * </pre>
   */
  public static final class IntegrationServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<IntegrationServiceBlockingStub> {
    private IntegrationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected IntegrationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new IntegrationServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListProviders: The enabled providers with the form fields of the credentials (never the spec). Permission: integration:connection:use.
     * </pre>
     */
    public integration.v1.Integration.ListProvidersResponse listProviders(integration.v1.Integration.ListProvidersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListProvidersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateConnection: Links an account (the credentials are sealed at once and never returned). Permission: integration:connection:use.
     * </pre>
     */
    public integration.v1.Integration.CreateConnectionResponse createConnection(integration.v1.Integration.CreateConnectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateConnectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateConnection: Changes the label, the credentials (overwritten), the consumers and their settings, or pauses/resumes. Permission: integration:connection:use.
     * </pre>
     */
    public integration.v1.Integration.UpdateConnectionResponse updateConnection(integration.v1.Integration.UpdateConnectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateConnectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteConnection: Deletes the connection with its credentials, records and changes; the sync stops. Permission: integration:connection:use.
     * </pre>
     */
    public integration.v1.Integration.DeleteConnectionResponse deleteConnection(integration.v1.Integration.DeleteConnectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteConnectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListConnections: The connections of a workspace. Permission: integration:connection:use.
     * </pre>
     */
    public integration.v1.Integration.ListConnectionsResponse listConnections(integration.v1.Integration.ListConnectionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListConnectionsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SyncConnection: Schedules every dataset of the connection for the next worker run (rate limited). Permission: integration:connection:use.
     * </pre>
     */
    public integration.v1.Integration.SyncConnectionResponse syncConnection(integration.v1.Integration.SyncConnectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSyncConnectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ResumeConnection: Answers the code (OTP, captcha) a login asked for: the service sends it to the provider and, when it is accepted, the connection is active again with a session it keeps sealed. A refused code is an answer (ok=false), not an error. Permission: integration:connection:use.
     * </pre>
     */
    public integration.v1.Integration.ResumeConnectionResponse resumeConnection(integration.v1.Integration.ResumeConnectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResumeConnectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListRecords: The records of a connection by kind, optionally within [from, to] (YYYY-MM-DD, on occurred_at). Permission: integration:connection:use.
     * </pre>
     */
    public integration.v1.Integration.ListRecordsResponse listRecords(integration.v1.Integration.ListRecordsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRecordsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * StreamEvents: The realtime channel of the connections of the caller in a workspace: `ready` first, then an event whenever one of their connections changes (a sync finished or failed, an edit made on another device) and a heartbeat every 25 seconds. No data travels: the client reads again. Permission: integration:connection:use.
     * </pre>
     */
    public java.util.Iterator<integration.v1.Integration.StreamEventsResponse> streamEvents(
        integration.v1.Integration.StreamEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AdminListProviders: Every provider, enabled or not, without the spec. Permission: integration:provider:admin.
     * </pre>
     */
    public integration.v1.Integration.AdminListProvidersResponse adminListProviders(integration.v1.Integration.AdminListProvidersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAdminListProvidersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AdminGetProvider: One provider with its spec and the history of the versions. Permission: integration:provider:admin.
     * </pre>
     */
    public integration.v1.Integration.AdminGetProviderResponse adminGetProvider(integration.v1.Integration.AdminGetProviderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAdminGetProviderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AdminPutProvider: Creates or replaces a provider; a changed spec raises spec_version and enabling needs the spec to have passed the test. Permission: integration:provider:admin.
     * </pre>
     */
    public integration.v1.Integration.AdminPutProviderResponse adminPutProvider(integration.v1.Integration.AdminPutProviderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAdminPutProviderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AdminTestProvider: Runs a spec with credentials that exist only in this request; returns the masked trace and up to three mapped records. Permission: integration:provider:admin.
     * </pre>
     */
    public integration.v1.Integration.AdminTestProviderResponse adminTestProvider(integration.v1.Integration.AdminTestProviderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAdminTestProviderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AdminValidateSpec: Checks a spec without saving or calling anything: the answer says what is wrong and where. Permission: integration:provider:admin.
     * </pre>
     */
    public integration.v1.Integration.AdminValidateSpecResponse adminValidateSpec(integration.v1.Integration.AdminValidateSpecRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAdminValidateSpecMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListChanges: The change log of the connections that opted in to the calling app, in id order after after_id. Internal (no gateway route). Permission: integration:record:read.
     * </pre>
     */
    public integration.v1.Integration.ListChangesResponse listChanges(integration.v1.Integration.ListChangesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListChangesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetRecords: The current state of records by id, only those of connections that opted in to the calling app. Internal. Permission: integration:record:read.
     * </pre>
     */
    public integration.v1.Integration.GetRecordsResponse getRecords(integration.v1.Integration.GetRecordsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRecordsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ResetWorkspaceData: Deletes every connection (and with it its secrets, sync state and records) and the change log of a personal workspace. Internal (no gateway route): called by the workspace service. Idempotent. Permission: integration:workspace:reset.
     * </pre>
     */
    public integration.v1.Integration.ResetWorkspaceDataResponse resetWorkspaceData(integration.v1.Integration.ResetWorkspaceDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResetWorkspaceDataMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service IntegrationService.
   * <pre>
   * IntegrationService links the accounts of a user at a provider (electricity, water, internet...), pulls their data on a
   * schedule and keeps it as normalized records that every app may read: the bill app imports invoices, a usage app
   * charts the consumption.
   * A provider is data (its `spec`, edited by an administrator); a connection is the account of a user at a provider in a
   * workspace; a dataset is one stream of a provider with a `kind` (invoice | usage) and its own schedule; a record is one
   * normalized row, unique per (connection, dataset, external_key).
   * Credentials are write-only: no call returns them, only `has_credentials`.
   * Connection status: active | paused | error | action_required.
   * Errors carry a stable `reason` and params.
   * </pre>
   */
  public static final class IntegrationServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<IntegrationServiceFutureStub> {
    private IntegrationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected IntegrationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new IntegrationServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListProviders: The enabled providers with the form fields of the credentials (never the spec). Permission: integration:connection:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.ListProvidersResponse> listProviders(
        integration.v1.Integration.ListProvidersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListProvidersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateConnection: Links an account (the credentials are sealed at once and never returned). Permission: integration:connection:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.CreateConnectionResponse> createConnection(
        integration.v1.Integration.CreateConnectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateConnectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateConnection: Changes the label, the credentials (overwritten), the consumers and their settings, or pauses/resumes. Permission: integration:connection:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.UpdateConnectionResponse> updateConnection(
        integration.v1.Integration.UpdateConnectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateConnectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteConnection: Deletes the connection with its credentials, records and changes; the sync stops. Permission: integration:connection:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.DeleteConnectionResponse> deleteConnection(
        integration.v1.Integration.DeleteConnectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteConnectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListConnections: The connections of a workspace. Permission: integration:connection:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.ListConnectionsResponse> listConnections(
        integration.v1.Integration.ListConnectionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListConnectionsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SyncConnection: Schedules every dataset of the connection for the next worker run (rate limited). Permission: integration:connection:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.SyncConnectionResponse> syncConnection(
        integration.v1.Integration.SyncConnectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSyncConnectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ResumeConnection: Answers the code (OTP, captcha) a login asked for: the service sends it to the provider and, when it is accepted, the connection is active again with a session it keeps sealed. A refused code is an answer (ok=false), not an error. Permission: integration:connection:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.ResumeConnectionResponse> resumeConnection(
        integration.v1.Integration.ResumeConnectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResumeConnectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListRecords: The records of a connection by kind, optionally within [from, to] (YYYY-MM-DD, on occurred_at). Permission: integration:connection:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.ListRecordsResponse> listRecords(
        integration.v1.Integration.ListRecordsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRecordsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AdminListProviders: Every provider, enabled or not, without the spec. Permission: integration:provider:admin.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.AdminListProvidersResponse> adminListProviders(
        integration.v1.Integration.AdminListProvidersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAdminListProvidersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AdminGetProvider: One provider with its spec and the history of the versions. Permission: integration:provider:admin.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.AdminGetProviderResponse> adminGetProvider(
        integration.v1.Integration.AdminGetProviderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAdminGetProviderMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AdminPutProvider: Creates or replaces a provider; a changed spec raises spec_version and enabling needs the spec to have passed the test. Permission: integration:provider:admin.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.AdminPutProviderResponse> adminPutProvider(
        integration.v1.Integration.AdminPutProviderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAdminPutProviderMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AdminTestProvider: Runs a spec with credentials that exist only in this request; returns the masked trace and up to three mapped records. Permission: integration:provider:admin.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.AdminTestProviderResponse> adminTestProvider(
        integration.v1.Integration.AdminTestProviderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAdminTestProviderMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AdminValidateSpec: Checks a spec without saving or calling anything: the answer says what is wrong and where. Permission: integration:provider:admin.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.AdminValidateSpecResponse> adminValidateSpec(
        integration.v1.Integration.AdminValidateSpecRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAdminValidateSpecMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListChanges: The change log of the connections that opted in to the calling app, in id order after after_id. Internal (no gateway route). Permission: integration:record:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.ListChangesResponse> listChanges(
        integration.v1.Integration.ListChangesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListChangesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetRecords: The current state of records by id, only those of connections that opted in to the calling app. Internal. Permission: integration:record:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.GetRecordsResponse> getRecords(
        integration.v1.Integration.GetRecordsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRecordsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ResetWorkspaceData: Deletes every connection (and with it its secrets, sync state and records) and the change log of a personal workspace. Internal (no gateway route): called by the workspace service. Idempotent. Permission: integration:workspace:reset.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<integration.v1.Integration.ResetWorkspaceDataResponse> resetWorkspaceData(
        integration.v1.Integration.ResetWorkspaceDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResetWorkspaceDataMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_PROVIDERS = 0;
  private static final int METHODID_CREATE_CONNECTION = 1;
  private static final int METHODID_UPDATE_CONNECTION = 2;
  private static final int METHODID_DELETE_CONNECTION = 3;
  private static final int METHODID_LIST_CONNECTIONS = 4;
  private static final int METHODID_SYNC_CONNECTION = 5;
  private static final int METHODID_RESUME_CONNECTION = 6;
  private static final int METHODID_LIST_RECORDS = 7;
  private static final int METHODID_STREAM_EVENTS = 8;
  private static final int METHODID_ADMIN_LIST_PROVIDERS = 9;
  private static final int METHODID_ADMIN_GET_PROVIDER = 10;
  private static final int METHODID_ADMIN_PUT_PROVIDER = 11;
  private static final int METHODID_ADMIN_TEST_PROVIDER = 12;
  private static final int METHODID_ADMIN_VALIDATE_SPEC = 13;
  private static final int METHODID_LIST_CHANGES = 14;
  private static final int METHODID_GET_RECORDS = 15;
  private static final int METHODID_RESET_WORKSPACE_DATA = 16;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_PROVIDERS:
          serviceImpl.listProviders((integration.v1.Integration.ListProvidersRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.ListProvidersResponse>) responseObserver);
          break;
        case METHODID_CREATE_CONNECTION:
          serviceImpl.createConnection((integration.v1.Integration.CreateConnectionRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.CreateConnectionResponse>) responseObserver);
          break;
        case METHODID_UPDATE_CONNECTION:
          serviceImpl.updateConnection((integration.v1.Integration.UpdateConnectionRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.UpdateConnectionResponse>) responseObserver);
          break;
        case METHODID_DELETE_CONNECTION:
          serviceImpl.deleteConnection((integration.v1.Integration.DeleteConnectionRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.DeleteConnectionResponse>) responseObserver);
          break;
        case METHODID_LIST_CONNECTIONS:
          serviceImpl.listConnections((integration.v1.Integration.ListConnectionsRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.ListConnectionsResponse>) responseObserver);
          break;
        case METHODID_SYNC_CONNECTION:
          serviceImpl.syncConnection((integration.v1.Integration.SyncConnectionRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.SyncConnectionResponse>) responseObserver);
          break;
        case METHODID_RESUME_CONNECTION:
          serviceImpl.resumeConnection((integration.v1.Integration.ResumeConnectionRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.ResumeConnectionResponse>) responseObserver);
          break;
        case METHODID_LIST_RECORDS:
          serviceImpl.listRecords((integration.v1.Integration.ListRecordsRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.ListRecordsResponse>) responseObserver);
          break;
        case METHODID_STREAM_EVENTS:
          serviceImpl.streamEvents((integration.v1.Integration.StreamEventsRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.StreamEventsResponse>) responseObserver);
          break;
        case METHODID_ADMIN_LIST_PROVIDERS:
          serviceImpl.adminListProviders((integration.v1.Integration.AdminListProvidersRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.AdminListProvidersResponse>) responseObserver);
          break;
        case METHODID_ADMIN_GET_PROVIDER:
          serviceImpl.adminGetProvider((integration.v1.Integration.AdminGetProviderRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.AdminGetProviderResponse>) responseObserver);
          break;
        case METHODID_ADMIN_PUT_PROVIDER:
          serviceImpl.adminPutProvider((integration.v1.Integration.AdminPutProviderRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.AdminPutProviderResponse>) responseObserver);
          break;
        case METHODID_ADMIN_TEST_PROVIDER:
          serviceImpl.adminTestProvider((integration.v1.Integration.AdminTestProviderRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.AdminTestProviderResponse>) responseObserver);
          break;
        case METHODID_ADMIN_VALIDATE_SPEC:
          serviceImpl.adminValidateSpec((integration.v1.Integration.AdminValidateSpecRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.AdminValidateSpecResponse>) responseObserver);
          break;
        case METHODID_LIST_CHANGES:
          serviceImpl.listChanges((integration.v1.Integration.ListChangesRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.ListChangesResponse>) responseObserver);
          break;
        case METHODID_GET_RECORDS:
          serviceImpl.getRecords((integration.v1.Integration.GetRecordsRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.GetRecordsResponse>) responseObserver);
          break;
        case METHODID_RESET_WORKSPACE_DATA:
          serviceImpl.resetWorkspaceData((integration.v1.Integration.ResetWorkspaceDataRequest) request,
              (io.grpc.stub.StreamObserver<integration.v1.Integration.ResetWorkspaceDataResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getListProvidersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.ListProvidersRequest,
              integration.v1.Integration.ListProvidersResponse>(
                service, METHODID_LIST_PROVIDERS)))
        .addMethod(
          getCreateConnectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.CreateConnectionRequest,
              integration.v1.Integration.CreateConnectionResponse>(
                service, METHODID_CREATE_CONNECTION)))
        .addMethod(
          getUpdateConnectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.UpdateConnectionRequest,
              integration.v1.Integration.UpdateConnectionResponse>(
                service, METHODID_UPDATE_CONNECTION)))
        .addMethod(
          getDeleteConnectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.DeleteConnectionRequest,
              integration.v1.Integration.DeleteConnectionResponse>(
                service, METHODID_DELETE_CONNECTION)))
        .addMethod(
          getListConnectionsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.ListConnectionsRequest,
              integration.v1.Integration.ListConnectionsResponse>(
                service, METHODID_LIST_CONNECTIONS)))
        .addMethod(
          getSyncConnectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.SyncConnectionRequest,
              integration.v1.Integration.SyncConnectionResponse>(
                service, METHODID_SYNC_CONNECTION)))
        .addMethod(
          getResumeConnectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.ResumeConnectionRequest,
              integration.v1.Integration.ResumeConnectionResponse>(
                service, METHODID_RESUME_CONNECTION)))
        .addMethod(
          getListRecordsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.ListRecordsRequest,
              integration.v1.Integration.ListRecordsResponse>(
                service, METHODID_LIST_RECORDS)))
        .addMethod(
          getStreamEventsMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              integration.v1.Integration.StreamEventsRequest,
              integration.v1.Integration.StreamEventsResponse>(
                service, METHODID_STREAM_EVENTS)))
        .addMethod(
          getAdminListProvidersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.AdminListProvidersRequest,
              integration.v1.Integration.AdminListProvidersResponse>(
                service, METHODID_ADMIN_LIST_PROVIDERS)))
        .addMethod(
          getAdminGetProviderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.AdminGetProviderRequest,
              integration.v1.Integration.AdminGetProviderResponse>(
                service, METHODID_ADMIN_GET_PROVIDER)))
        .addMethod(
          getAdminPutProviderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.AdminPutProviderRequest,
              integration.v1.Integration.AdminPutProviderResponse>(
                service, METHODID_ADMIN_PUT_PROVIDER)))
        .addMethod(
          getAdminTestProviderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.AdminTestProviderRequest,
              integration.v1.Integration.AdminTestProviderResponse>(
                service, METHODID_ADMIN_TEST_PROVIDER)))
        .addMethod(
          getAdminValidateSpecMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.AdminValidateSpecRequest,
              integration.v1.Integration.AdminValidateSpecResponse>(
                service, METHODID_ADMIN_VALIDATE_SPEC)))
        .addMethod(
          getListChangesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.ListChangesRequest,
              integration.v1.Integration.ListChangesResponse>(
                service, METHODID_LIST_CHANGES)))
        .addMethod(
          getGetRecordsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.GetRecordsRequest,
              integration.v1.Integration.GetRecordsResponse>(
                service, METHODID_GET_RECORDS)))
        .addMethod(
          getResetWorkspaceDataMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              integration.v1.Integration.ResetWorkspaceDataRequest,
              integration.v1.Integration.ResetWorkspaceDataResponse>(
                service, METHODID_RESET_WORKSPACE_DATA)))
        .build();
  }

  private static abstract class IntegrationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    IntegrationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return integration.v1.Integration.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("IntegrationService");
    }
  }

  private static final class IntegrationServiceFileDescriptorSupplier
      extends IntegrationServiceBaseDescriptorSupplier {
    IntegrationServiceFileDescriptorSupplier() {}
  }

  private static final class IntegrationServiceMethodDescriptorSupplier
      extends IntegrationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    IntegrationServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (IntegrationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new IntegrationServiceFileDescriptorSupplier())
              .addMethod(getListProvidersMethod())
              .addMethod(getCreateConnectionMethod())
              .addMethod(getUpdateConnectionMethod())
              .addMethod(getDeleteConnectionMethod())
              .addMethod(getListConnectionsMethod())
              .addMethod(getSyncConnectionMethod())
              .addMethod(getResumeConnectionMethod())
              .addMethod(getListRecordsMethod())
              .addMethod(getStreamEventsMethod())
              .addMethod(getAdminListProvidersMethod())
              .addMethod(getAdminGetProviderMethod())
              .addMethod(getAdminPutProviderMethod())
              .addMethod(getAdminTestProviderMethod())
              .addMethod(getAdminValidateSpecMethod())
              .addMethod(getListChangesMethod())
              .addMethod(getGetRecordsMethod())
              .addMethod(getResetWorkspaceDataMethod())
              .build();
        }
      }
    }
    return result;
  }
}
