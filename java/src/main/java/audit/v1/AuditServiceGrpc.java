package audit.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * AuditService keeps an append-only record of what users, workspaces and services did. Services record events
 * (RecordEvent/RecordEvents, or the Redis Stream audit:events); administrators, workspace owners and users read them
 * within what their visibility allows; administrators configure how long they are kept. The caller of a read is the
 * subject of the token, never a field of a request.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: audit/v1/audit.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AuditServiceGrpc {

  private AuditServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "audit.v1.AuditService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.RecordEventRequest,
      audit.v1.Audit.RecordEventResponse> getRecordEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RecordEvent",
      requestType = audit.v1.Audit.RecordEventRequest.class,
      responseType = audit.v1.Audit.RecordEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.RecordEventRequest,
      audit.v1.Audit.RecordEventResponse> getRecordEventMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.RecordEventRequest, audit.v1.Audit.RecordEventResponse> getRecordEventMethod;
    if ((getRecordEventMethod = AuditServiceGrpc.getRecordEventMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getRecordEventMethod = AuditServiceGrpc.getRecordEventMethod) == null) {
          AuditServiceGrpc.getRecordEventMethod = getRecordEventMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.RecordEventRequest, audit.v1.Audit.RecordEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RecordEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.RecordEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.RecordEventResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("RecordEvent"))
              .build();
        }
      }
    }
    return getRecordEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.RecordEventsRequest,
      audit.v1.Audit.RecordEventsResponse> getRecordEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RecordEvents",
      requestType = audit.v1.Audit.RecordEventsRequest.class,
      responseType = audit.v1.Audit.RecordEventsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.RecordEventsRequest,
      audit.v1.Audit.RecordEventsResponse> getRecordEventsMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.RecordEventsRequest, audit.v1.Audit.RecordEventsResponse> getRecordEventsMethod;
    if ((getRecordEventsMethod = AuditServiceGrpc.getRecordEventsMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getRecordEventsMethod = AuditServiceGrpc.getRecordEventsMethod) == null) {
          AuditServiceGrpc.getRecordEventsMethod = getRecordEventsMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.RecordEventsRequest, audit.v1.Audit.RecordEventsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RecordEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.RecordEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.RecordEventsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("RecordEvents"))
              .build();
        }
      }
    }
    return getRecordEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.ListEventsRequest,
      audit.v1.Audit.ListEventsResponse> getListEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListEvents",
      requestType = audit.v1.Audit.ListEventsRequest.class,
      responseType = audit.v1.Audit.ListEventsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.ListEventsRequest,
      audit.v1.Audit.ListEventsResponse> getListEventsMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.ListEventsRequest, audit.v1.Audit.ListEventsResponse> getListEventsMethod;
    if ((getListEventsMethod = AuditServiceGrpc.getListEventsMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getListEventsMethod = AuditServiceGrpc.getListEventsMethod) == null) {
          AuditServiceGrpc.getListEventsMethod = getListEventsMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.ListEventsRequest, audit.v1.Audit.ListEventsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.ListEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.ListEventsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("ListEvents"))
              .build();
        }
      }
    }
    return getListEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.GetEventRequest,
      audit.v1.Audit.GetEventResponse> getGetEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetEvent",
      requestType = audit.v1.Audit.GetEventRequest.class,
      responseType = audit.v1.Audit.GetEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.GetEventRequest,
      audit.v1.Audit.GetEventResponse> getGetEventMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.GetEventRequest, audit.v1.Audit.GetEventResponse> getGetEventMethod;
    if ((getGetEventMethod = AuditServiceGrpc.getGetEventMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getGetEventMethod = AuditServiceGrpc.getGetEventMethod) == null) {
          AuditServiceGrpc.getGetEventMethod = getGetEventMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.GetEventRequest, audit.v1.Audit.GetEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.GetEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.GetEventResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("GetEvent"))
              .build();
        }
      }
    }
    return getGetEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.GetActionNamesRequest,
      audit.v1.Audit.GetActionNamesResponse> getGetActionNamesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetActionNames",
      requestType = audit.v1.Audit.GetActionNamesRequest.class,
      responseType = audit.v1.Audit.GetActionNamesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.GetActionNamesRequest,
      audit.v1.Audit.GetActionNamesResponse> getGetActionNamesMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.GetActionNamesRequest, audit.v1.Audit.GetActionNamesResponse> getGetActionNamesMethod;
    if ((getGetActionNamesMethod = AuditServiceGrpc.getGetActionNamesMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getGetActionNamesMethod = AuditServiceGrpc.getGetActionNamesMethod) == null) {
          AuditServiceGrpc.getGetActionNamesMethod = getGetActionNamesMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.GetActionNamesRequest, audit.v1.Audit.GetActionNamesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetActionNames"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.GetActionNamesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.GetActionNamesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("GetActionNames"))
              .build();
        }
      }
    }
    return getGetActionNamesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.ListMyEventsRequest,
      audit.v1.Audit.ListMyEventsResponse> getListMyEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMyEvents",
      requestType = audit.v1.Audit.ListMyEventsRequest.class,
      responseType = audit.v1.Audit.ListMyEventsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.ListMyEventsRequest,
      audit.v1.Audit.ListMyEventsResponse> getListMyEventsMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.ListMyEventsRequest, audit.v1.Audit.ListMyEventsResponse> getListMyEventsMethod;
    if ((getListMyEventsMethod = AuditServiceGrpc.getListMyEventsMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getListMyEventsMethod = AuditServiceGrpc.getListMyEventsMethod) == null) {
          AuditServiceGrpc.getListMyEventsMethod = getListMyEventsMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.ListMyEventsRequest, audit.v1.Audit.ListMyEventsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMyEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.ListMyEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.ListMyEventsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("ListMyEvents"))
              .build();
        }
      }
    }
    return getListMyEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.ListWorkspaceEventsRequest,
      audit.v1.Audit.ListWorkspaceEventsResponse> getListWorkspaceEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListWorkspaceEvents",
      requestType = audit.v1.Audit.ListWorkspaceEventsRequest.class,
      responseType = audit.v1.Audit.ListWorkspaceEventsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.ListWorkspaceEventsRequest,
      audit.v1.Audit.ListWorkspaceEventsResponse> getListWorkspaceEventsMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.ListWorkspaceEventsRequest, audit.v1.Audit.ListWorkspaceEventsResponse> getListWorkspaceEventsMethod;
    if ((getListWorkspaceEventsMethod = AuditServiceGrpc.getListWorkspaceEventsMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getListWorkspaceEventsMethod = AuditServiceGrpc.getListWorkspaceEventsMethod) == null) {
          AuditServiceGrpc.getListWorkspaceEventsMethod = getListWorkspaceEventsMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.ListWorkspaceEventsRequest, audit.v1.Audit.ListWorkspaceEventsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListWorkspaceEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.ListWorkspaceEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.ListWorkspaceEventsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("ListWorkspaceEvents"))
              .build();
        }
      }
    }
    return getListWorkspaceEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.GetRetentionRequest,
      audit.v1.Audit.GetRetentionResponse> getGetRetentionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRetention",
      requestType = audit.v1.Audit.GetRetentionRequest.class,
      responseType = audit.v1.Audit.GetRetentionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.GetRetentionRequest,
      audit.v1.Audit.GetRetentionResponse> getGetRetentionMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.GetRetentionRequest, audit.v1.Audit.GetRetentionResponse> getGetRetentionMethod;
    if ((getGetRetentionMethod = AuditServiceGrpc.getGetRetentionMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getGetRetentionMethod = AuditServiceGrpc.getGetRetentionMethod) == null) {
          AuditServiceGrpc.getGetRetentionMethod = getGetRetentionMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.GetRetentionRequest, audit.v1.Audit.GetRetentionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRetention"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.GetRetentionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.GetRetentionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("GetRetention"))
              .build();
        }
      }
    }
    return getGetRetentionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.SetRetentionRequest,
      audit.v1.Audit.SetRetentionResponse> getSetRetentionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetRetention",
      requestType = audit.v1.Audit.SetRetentionRequest.class,
      responseType = audit.v1.Audit.SetRetentionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.SetRetentionRequest,
      audit.v1.Audit.SetRetentionResponse> getSetRetentionMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.SetRetentionRequest, audit.v1.Audit.SetRetentionResponse> getSetRetentionMethod;
    if ((getSetRetentionMethod = AuditServiceGrpc.getSetRetentionMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getSetRetentionMethod = AuditServiceGrpc.getSetRetentionMethod) == null) {
          AuditServiceGrpc.getSetRetentionMethod = getSetRetentionMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.SetRetentionRequest, audit.v1.Audit.SetRetentionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetRetention"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.SetRetentionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.SetRetentionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("SetRetention"))
              .build();
        }
      }
    }
    return getSetRetentionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.SetCategoryRetentionRequest,
      audit.v1.Audit.SetCategoryRetentionResponse> getSetCategoryRetentionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetCategoryRetention",
      requestType = audit.v1.Audit.SetCategoryRetentionRequest.class,
      responseType = audit.v1.Audit.SetCategoryRetentionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.SetCategoryRetentionRequest,
      audit.v1.Audit.SetCategoryRetentionResponse> getSetCategoryRetentionMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.SetCategoryRetentionRequest, audit.v1.Audit.SetCategoryRetentionResponse> getSetCategoryRetentionMethod;
    if ((getSetCategoryRetentionMethod = AuditServiceGrpc.getSetCategoryRetentionMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getSetCategoryRetentionMethod = AuditServiceGrpc.getSetCategoryRetentionMethod) == null) {
          AuditServiceGrpc.getSetCategoryRetentionMethod = getSetCategoryRetentionMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.SetCategoryRetentionRequest, audit.v1.Audit.SetCategoryRetentionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetCategoryRetention"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.SetCategoryRetentionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.SetCategoryRetentionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("SetCategoryRetention"))
              .build();
        }
      }
    }
    return getSetCategoryRetentionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.DeleteCategoryRetentionRequest,
      audit.v1.Audit.DeleteCategoryRetentionResponse> getDeleteCategoryRetentionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteCategoryRetention",
      requestType = audit.v1.Audit.DeleteCategoryRetentionRequest.class,
      responseType = audit.v1.Audit.DeleteCategoryRetentionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.DeleteCategoryRetentionRequest,
      audit.v1.Audit.DeleteCategoryRetentionResponse> getDeleteCategoryRetentionMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.DeleteCategoryRetentionRequest, audit.v1.Audit.DeleteCategoryRetentionResponse> getDeleteCategoryRetentionMethod;
    if ((getDeleteCategoryRetentionMethod = AuditServiceGrpc.getDeleteCategoryRetentionMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getDeleteCategoryRetentionMethod = AuditServiceGrpc.getDeleteCategoryRetentionMethod) == null) {
          AuditServiceGrpc.getDeleteCategoryRetentionMethod = getDeleteCategoryRetentionMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.DeleteCategoryRetentionRequest, audit.v1.Audit.DeleteCategoryRetentionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteCategoryRetention"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.DeleteCategoryRetentionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.DeleteCategoryRetentionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("DeleteCategoryRetention"))
              .build();
        }
      }
    }
    return getDeleteCategoryRetentionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.SetWorkspaceRetentionRequest,
      audit.v1.Audit.SetWorkspaceRetentionResponse> getSetWorkspaceRetentionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetWorkspaceRetention",
      requestType = audit.v1.Audit.SetWorkspaceRetentionRequest.class,
      responseType = audit.v1.Audit.SetWorkspaceRetentionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.SetWorkspaceRetentionRequest,
      audit.v1.Audit.SetWorkspaceRetentionResponse> getSetWorkspaceRetentionMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.SetWorkspaceRetentionRequest, audit.v1.Audit.SetWorkspaceRetentionResponse> getSetWorkspaceRetentionMethod;
    if ((getSetWorkspaceRetentionMethod = AuditServiceGrpc.getSetWorkspaceRetentionMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getSetWorkspaceRetentionMethod = AuditServiceGrpc.getSetWorkspaceRetentionMethod) == null) {
          AuditServiceGrpc.getSetWorkspaceRetentionMethod = getSetWorkspaceRetentionMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.SetWorkspaceRetentionRequest, audit.v1.Audit.SetWorkspaceRetentionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetWorkspaceRetention"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.SetWorkspaceRetentionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.SetWorkspaceRetentionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("SetWorkspaceRetention"))
              .build();
        }
      }
    }
    return getSetWorkspaceRetentionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.DeleteWorkspaceRetentionRequest,
      audit.v1.Audit.DeleteWorkspaceRetentionResponse> getDeleteWorkspaceRetentionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteWorkspaceRetention",
      requestType = audit.v1.Audit.DeleteWorkspaceRetentionRequest.class,
      responseType = audit.v1.Audit.DeleteWorkspaceRetentionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.DeleteWorkspaceRetentionRequest,
      audit.v1.Audit.DeleteWorkspaceRetentionResponse> getDeleteWorkspaceRetentionMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.DeleteWorkspaceRetentionRequest, audit.v1.Audit.DeleteWorkspaceRetentionResponse> getDeleteWorkspaceRetentionMethod;
    if ((getDeleteWorkspaceRetentionMethod = AuditServiceGrpc.getDeleteWorkspaceRetentionMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getDeleteWorkspaceRetentionMethod = AuditServiceGrpc.getDeleteWorkspaceRetentionMethod) == null) {
          AuditServiceGrpc.getDeleteWorkspaceRetentionMethod = getDeleteWorkspaceRetentionMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.DeleteWorkspaceRetentionRequest, audit.v1.Audit.DeleteWorkspaceRetentionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteWorkspaceRetention"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.DeleteWorkspaceRetentionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.DeleteWorkspaceRetentionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("DeleteWorkspaceRetention"))
              .build();
        }
      }
    }
    return getDeleteWorkspaceRetentionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.RunPurgeNowRequest,
      audit.v1.Audit.RunPurgeNowResponse> getRunPurgeNowMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RunPurgeNow",
      requestType = audit.v1.Audit.RunPurgeNowRequest.class,
      responseType = audit.v1.Audit.RunPurgeNowResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.RunPurgeNowRequest,
      audit.v1.Audit.RunPurgeNowResponse> getRunPurgeNowMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.RunPurgeNowRequest, audit.v1.Audit.RunPurgeNowResponse> getRunPurgeNowMethod;
    if ((getRunPurgeNowMethod = AuditServiceGrpc.getRunPurgeNowMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getRunPurgeNowMethod = AuditServiceGrpc.getRunPurgeNowMethod) == null) {
          AuditServiceGrpc.getRunPurgeNowMethod = getRunPurgeNowMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.RunPurgeNowRequest, audit.v1.Audit.RunPurgeNowResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RunPurgeNow"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.RunPurgeNowRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.RunPurgeNowResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("RunPurgeNow"))
              .build();
        }
      }
    }
    return getRunPurgeNowMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.GetPurgeStatusRequest,
      audit.v1.Audit.GetPurgeStatusResponse> getGetPurgeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPurgeStatus",
      requestType = audit.v1.Audit.GetPurgeStatusRequest.class,
      responseType = audit.v1.Audit.GetPurgeStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.GetPurgeStatusRequest,
      audit.v1.Audit.GetPurgeStatusResponse> getGetPurgeStatusMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.GetPurgeStatusRequest, audit.v1.Audit.GetPurgeStatusResponse> getGetPurgeStatusMethod;
    if ((getGetPurgeStatusMethod = AuditServiceGrpc.getGetPurgeStatusMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getGetPurgeStatusMethod = AuditServiceGrpc.getGetPurgeStatusMethod) == null) {
          AuditServiceGrpc.getGetPurgeStatusMethod = getGetPurgeStatusMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.GetPurgeStatusRequest, audit.v1.Audit.GetPurgeStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPurgeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.GetPurgeStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.GetPurgeStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("GetPurgeStatus"))
              .build();
        }
      }
    }
    return getGetPurgeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.StartExportRequest,
      audit.v1.Audit.StartExportResponse> getStartExportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StartExport",
      requestType = audit.v1.Audit.StartExportRequest.class,
      responseType = audit.v1.Audit.StartExportResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.StartExportRequest,
      audit.v1.Audit.StartExportResponse> getStartExportMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.StartExportRequest, audit.v1.Audit.StartExportResponse> getStartExportMethod;
    if ((getStartExportMethod = AuditServiceGrpc.getStartExportMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getStartExportMethod = AuditServiceGrpc.getStartExportMethod) == null) {
          AuditServiceGrpc.getStartExportMethod = getStartExportMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.StartExportRequest, audit.v1.Audit.StartExportResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StartExport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.StartExportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.StartExportResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("StartExport"))
              .build();
        }
      }
    }
    return getStartExportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.GetExportStatusRequest,
      audit.v1.Audit.GetExportStatusResponse> getGetExportStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetExportStatus",
      requestType = audit.v1.Audit.GetExportStatusRequest.class,
      responseType = audit.v1.Audit.GetExportStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.GetExportStatusRequest,
      audit.v1.Audit.GetExportStatusResponse> getGetExportStatusMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.GetExportStatusRequest, audit.v1.Audit.GetExportStatusResponse> getGetExportStatusMethod;
    if ((getGetExportStatusMethod = AuditServiceGrpc.getGetExportStatusMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getGetExportStatusMethod = AuditServiceGrpc.getGetExportStatusMethod) == null) {
          AuditServiceGrpc.getGetExportStatusMethod = getGetExportStatusMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.GetExportStatusRequest, audit.v1.Audit.GetExportStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetExportStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.GetExportStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.GetExportStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("GetExportStatus"))
              .build();
        }
      }
    }
    return getGetExportStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.ListMyExportsRequest,
      audit.v1.Audit.ListMyExportsResponse> getListMyExportsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMyExports",
      requestType = audit.v1.Audit.ListMyExportsRequest.class,
      responseType = audit.v1.Audit.ListMyExportsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.ListMyExportsRequest,
      audit.v1.Audit.ListMyExportsResponse> getListMyExportsMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.ListMyExportsRequest, audit.v1.Audit.ListMyExportsResponse> getListMyExportsMethod;
    if ((getListMyExportsMethod = AuditServiceGrpc.getListMyExportsMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getListMyExportsMethod = AuditServiceGrpc.getListMyExportsMethod) == null) {
          AuditServiceGrpc.getListMyExportsMethod = getListMyExportsMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.ListMyExportsRequest, audit.v1.Audit.ListMyExportsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMyExports"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.ListMyExportsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.ListMyExportsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("ListMyExports"))
              .build();
        }
      }
    }
    return getListMyExportsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.CancelExportRequest,
      audit.v1.Audit.CancelExportResponse> getCancelExportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CancelExport",
      requestType = audit.v1.Audit.CancelExportRequest.class,
      responseType = audit.v1.Audit.CancelExportResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.CancelExportRequest,
      audit.v1.Audit.CancelExportResponse> getCancelExportMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.CancelExportRequest, audit.v1.Audit.CancelExportResponse> getCancelExportMethod;
    if ((getCancelExportMethod = AuditServiceGrpc.getCancelExportMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getCancelExportMethod = AuditServiceGrpc.getCancelExportMethod) == null) {
          AuditServiceGrpc.getCancelExportMethod = getCancelExportMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.CancelExportRequest, audit.v1.Audit.CancelExportResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelExport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.CancelExportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.CancelExportResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("CancelExport"))
              .build();
        }
      }
    }
    return getCancelExportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.DownloadExportRequest,
      audit.v1.Audit.DownloadExportResponse> getDownloadExportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DownloadExport",
      requestType = audit.v1.Audit.DownloadExportRequest.class,
      responseType = audit.v1.Audit.DownloadExportResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.DownloadExportRequest,
      audit.v1.Audit.DownloadExportResponse> getDownloadExportMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.DownloadExportRequest, audit.v1.Audit.DownloadExportResponse> getDownloadExportMethod;
    if ((getDownloadExportMethod = AuditServiceGrpc.getDownloadExportMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getDownloadExportMethod = AuditServiceGrpc.getDownloadExportMethod) == null) {
          AuditServiceGrpc.getDownloadExportMethod = getDownloadExportMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.DownloadExportRequest, audit.v1.Audit.DownloadExportResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DownloadExport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.DownloadExportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.DownloadExportResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("DownloadExport"))
              .build();
        }
      }
    }
    return getDownloadExportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.VerifyChainRequest,
      audit.v1.Audit.VerifyChainResponse> getVerifyChainMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "VerifyChain",
      requestType = audit.v1.Audit.VerifyChainRequest.class,
      responseType = audit.v1.Audit.VerifyChainResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.VerifyChainRequest,
      audit.v1.Audit.VerifyChainResponse> getVerifyChainMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.VerifyChainRequest, audit.v1.Audit.VerifyChainResponse> getVerifyChainMethod;
    if ((getVerifyChainMethod = AuditServiceGrpc.getVerifyChainMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getVerifyChainMethod = AuditServiceGrpc.getVerifyChainMethod) == null) {
          AuditServiceGrpc.getVerifyChainMethod = getVerifyChainMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.VerifyChainRequest, audit.v1.Audit.VerifyChainResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "VerifyChain"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.VerifyChainRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.VerifyChainResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("VerifyChain"))
              .build();
        }
      }
    }
    return getVerifyChainMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.AnonymizeUserRequest,
      audit.v1.Audit.AnonymizeUserResponse> getAnonymizeUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AnonymizeUser",
      requestType = audit.v1.Audit.AnonymizeUserRequest.class,
      responseType = audit.v1.Audit.AnonymizeUserResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.AnonymizeUserRequest,
      audit.v1.Audit.AnonymizeUserResponse> getAnonymizeUserMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.AnonymizeUserRequest, audit.v1.Audit.AnonymizeUserResponse> getAnonymizeUserMethod;
    if ((getAnonymizeUserMethod = AuditServiceGrpc.getAnonymizeUserMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getAnonymizeUserMethod = AuditServiceGrpc.getAnonymizeUserMethod) == null) {
          AuditServiceGrpc.getAnonymizeUserMethod = getAnonymizeUserMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.AnonymizeUserRequest, audit.v1.Audit.AnonymizeUserResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AnonymizeUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.AnonymizeUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.AnonymizeUserResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("AnonymizeUser"))
              .build();
        }
      }
    }
    return getAnonymizeUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.ListAlertRulesRequest,
      audit.v1.Audit.ListAlertRulesResponse> getListAlertRulesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListAlertRules",
      requestType = audit.v1.Audit.ListAlertRulesRequest.class,
      responseType = audit.v1.Audit.ListAlertRulesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.ListAlertRulesRequest,
      audit.v1.Audit.ListAlertRulesResponse> getListAlertRulesMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.ListAlertRulesRequest, audit.v1.Audit.ListAlertRulesResponse> getListAlertRulesMethod;
    if ((getListAlertRulesMethod = AuditServiceGrpc.getListAlertRulesMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getListAlertRulesMethod = AuditServiceGrpc.getListAlertRulesMethod) == null) {
          AuditServiceGrpc.getListAlertRulesMethod = getListAlertRulesMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.ListAlertRulesRequest, audit.v1.Audit.ListAlertRulesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListAlertRules"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.ListAlertRulesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.ListAlertRulesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("ListAlertRules"))
              .build();
        }
      }
    }
    return getListAlertRulesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.SetAlertRuleRequest,
      audit.v1.Audit.SetAlertRuleResponse> getSetAlertRuleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetAlertRule",
      requestType = audit.v1.Audit.SetAlertRuleRequest.class,
      responseType = audit.v1.Audit.SetAlertRuleResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.SetAlertRuleRequest,
      audit.v1.Audit.SetAlertRuleResponse> getSetAlertRuleMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.SetAlertRuleRequest, audit.v1.Audit.SetAlertRuleResponse> getSetAlertRuleMethod;
    if ((getSetAlertRuleMethod = AuditServiceGrpc.getSetAlertRuleMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getSetAlertRuleMethod = AuditServiceGrpc.getSetAlertRuleMethod) == null) {
          AuditServiceGrpc.getSetAlertRuleMethod = getSetAlertRuleMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.SetAlertRuleRequest, audit.v1.Audit.SetAlertRuleResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetAlertRule"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.SetAlertRuleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.SetAlertRuleResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("SetAlertRule"))
              .build();
        }
      }
    }
    return getSetAlertRuleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<audit.v1.Audit.DeleteAlertRuleRequest,
      audit.v1.Audit.DeleteAlertRuleResponse> getDeleteAlertRuleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteAlertRule",
      requestType = audit.v1.Audit.DeleteAlertRuleRequest.class,
      responseType = audit.v1.Audit.DeleteAlertRuleResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<audit.v1.Audit.DeleteAlertRuleRequest,
      audit.v1.Audit.DeleteAlertRuleResponse> getDeleteAlertRuleMethod() {
    io.grpc.MethodDescriptor<audit.v1.Audit.DeleteAlertRuleRequest, audit.v1.Audit.DeleteAlertRuleResponse> getDeleteAlertRuleMethod;
    if ((getDeleteAlertRuleMethod = AuditServiceGrpc.getDeleteAlertRuleMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getDeleteAlertRuleMethod = AuditServiceGrpc.getDeleteAlertRuleMethod) == null) {
          AuditServiceGrpc.getDeleteAlertRuleMethod = getDeleteAlertRuleMethod =
              io.grpc.MethodDescriptor.<audit.v1.Audit.DeleteAlertRuleRequest, audit.v1.Audit.DeleteAlertRuleResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteAlertRule"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.DeleteAlertRuleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  audit.v1.Audit.DeleteAlertRuleResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("DeleteAlertRule"))
              .build();
        }
      }
    }
    return getDeleteAlertRuleMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AuditServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuditServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuditServiceStub>() {
        @java.lang.Override
        public AuditServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuditServiceStub(channel, callOptions);
        }
      };
    return AuditServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AuditServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuditServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuditServiceBlockingStub>() {
        @java.lang.Override
        public AuditServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuditServiceBlockingStub(channel, callOptions);
        }
      };
    return AuditServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AuditServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuditServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuditServiceFutureStub>() {
        @java.lang.Override
        public AuditServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuditServiceFutureStub(channel, callOptions);
        }
      };
    return AuditServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * AuditService keeps an append-only record of what users, workspaces and services did. Services record events
   * (RecordEvent/RecordEvents, or the Redis Stream audit:events); administrators, workspace owners and users read them
   * within what their visibility allows; administrators configure how long they are kept. The caller of a read is the
   * subject of the token, never a field of a request.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * RecordEvent stores one event. The same (service, idempotency_key) stores it once. Permission: audit:event:write.
     * </pre>
     */
    default void recordEvent(audit.v1.Audit.RecordEventRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.RecordEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRecordEventMethod(), responseObserver);
    }

    /**
     * <pre>
     * RecordEvents stores up to 500 events; each one is stored or rejected on its own. Permission: audit:event:write.
     * </pre>
     */
    default void recordEvents(audit.v1.Audit.RecordEventsRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.RecordEventsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRecordEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListEvents lists events of every visibility, newest first. Permission: audit:event:read.
     * </pre>
     */
    default void listEvents(audit.v1.Audit.ListEventsRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.ListEventsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetEvent returns one event. Permission: audit:event:read.
     * </pre>
     */
    default void getEvent(audit.v1.Audit.GetEventRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.GetEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetEventMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetActionNames returns the name of every action in every language, the one list the admin app, the portal and the
     * PDF export share. Any signed-in user.
     * </pre>
     */
    default void getActionNames(audit.v1.Audit.GetActionNamesRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.GetActionNamesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetActionNamesMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListMyEvents lists the security events (visibility self) of the caller, with the ip and the device. Any signed-in
     * user.
     * </pre>
     */
    default void listMyEvents(audit.v1.Audit.ListMyEventsRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.ListMyEventsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMyEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListWorkspaceEvents lists the events (visibility self or workspace) of a workspace the caller owns or administers,
     * without ip and device. NOT_FOUND for any other caller. Any signed-in user.
     * </pre>
     */
    default void listWorkspaceEvents(audit.v1.Audit.ListWorkspaceEventsRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.ListWorkspaceEventsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListWorkspaceEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetRetention returns the global retention, the one of every category and the one of every workspace that has its
     * own. Permission: audit:retention:manage.
     * </pre>
     */
    default void getRetention(audit.v1.Audit.GetRetentionRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.GetRetentionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRetentionMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetRetention sets the global retention in days. Permission: audit:retention:manage.
     * </pre>
     */
    default void setRetention(audit.v1.Audit.SetRetentionRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.SetRetentionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetRetentionMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetCategoryRetention sets the retention of one category. Permission: audit:retention:manage.
     * </pre>
     */
    default void setCategoryRetention(audit.v1.Audit.SetCategoryRetentionRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.SetCategoryRetentionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetCategoryRetentionMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteCategoryRetention removes the retention of a category (the global one applies again). Permission:
     * audit:retention:manage.
     * </pre>
     */
    default void deleteCategoryRetention(audit.v1.Audit.DeleteCategoryRetentionRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.DeleteCategoryRetentionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteCategoryRetentionMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetWorkspaceRetention sets the retention of one workspace. Permission: audit:retention:manage.
     * </pre>
     */
    default void setWorkspaceRetention(audit.v1.Audit.SetWorkspaceRetentionRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.SetWorkspaceRetentionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetWorkspaceRetentionMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteWorkspaceRetention removes the retention of a workspace (its category or the global one applies again).
     * Permission: audit:retention:manage.
     * </pre>
     */
    default void deleteWorkspaceRetention(audit.v1.Audit.DeleteWorkspaceRetentionRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.DeleteWorkspaceRetentionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteWorkspaceRetentionMethod(), responseObserver);
    }

    /**
     * <pre>
     * RunPurgeNow asks the worker to delete the expired events now. Permission: audit:retention:manage.
     * </pre>
     */
    default void runPurgeNow(audit.v1.Audit.RunPurgeNowRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.RunPurgeNowResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRunPurgeNowMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetPurgeStatus returns the state and the result of the latest purge. Permission: audit:retention:manage.
     * </pre>
     */
    default void getPurgeStatus(audit.v1.Audit.GetPurgeStatusRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.GetPurgeStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPurgeStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * StartExport queues an export and returns at once; the worker builds the file. scope ADMIN needs
     * audit:event:export, WORKSPACE the owner or admin role, ME nothing. Any signed-in user (checked per scope).
     * </pre>
     */
    default void startExport(audit.v1.Audit.StartExportRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.StartExportResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStartExportMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetExportStatus returns the state of an export of the caller (an administrator sees every export). Any
     * signed-in user.
     * </pre>
     */
    default void getExportStatus(audit.v1.Audit.GetExportStatusRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.GetExportStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetExportStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListMyExports lists the exports the caller started. Any signed-in user.
     * </pre>
     */
    default void listMyExports(audit.v1.Audit.ListMyExportsRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.ListMyExportsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMyExportsMethod(), responseObserver);
    }

    /**
     * <pre>
     * CancelExport cancels a queued or running export of the caller. Any signed-in user.
     * </pre>
     */
    default void cancelExport(audit.v1.Audit.CancelExportRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.CancelExportResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelExportMethod(), responseObserver);
    }

    /**
     * <pre>
     * DownloadExport streams the file of a finished export of the caller. Any signed-in user.
     * </pre>
     */
    default void downloadExport(audit.v1.Audit.DownloadExportRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.DownloadExportResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDownloadExportMethod(), responseObserver);
    }

    /**
     * <pre>
     * VerifyChain checks the hash chain of the stored events (and tells the first break). Permission:
     * audit:integrity:verify.
     * </pre>
     */
    default void verifyChain(audit.v1.Audit.VerifyChainRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.VerifyChainResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVerifyChainMethod(), responseObserver);
    }

    /**
     * <pre>
     * AnonymizeUser removes the personal data (ip, device, user id) of a user from every event, keeping the events
     * and the chain valid. Called by identity when a user is deleted. Permission: audit:privacy:anonymize.
     * </pre>
     */
    default void anonymizeUser(audit.v1.Audit.AnonymizeUserRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.AnonymizeUserResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAnonymizeUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListAlertRules lists the alert rules. Permission: audit:alert:manage.
     * </pre>
     */
    default void listAlertRules(audit.v1.Audit.ListAlertRulesRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.ListAlertRulesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListAlertRulesMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetAlertRule creates or replaces an alert rule. Permission: audit:alert:manage.
     * </pre>
     */
    default void setAlertRule(audit.v1.Audit.SetAlertRuleRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.SetAlertRuleResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetAlertRuleMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteAlertRule deletes an alert rule. Permission: audit:alert:manage.
     * </pre>
     */
    default void deleteAlertRule(audit.v1.Audit.DeleteAlertRuleRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.DeleteAlertRuleResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteAlertRuleMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service AuditService.
   * <pre>
   * AuditService keeps an append-only record of what users, workspaces and services did. Services record events
   * (RecordEvent/RecordEvents, or the Redis Stream audit:events); administrators, workspace owners and users read them
   * within what their visibility allows; administrators configure how long they are kept. The caller of a read is the
   * subject of the token, never a field of a request.
   * </pre>
   */
  public static abstract class AuditServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return AuditServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service AuditService.
   * <pre>
   * AuditService keeps an append-only record of what users, workspaces and services did. Services record events
   * (RecordEvent/RecordEvents, or the Redis Stream audit:events); administrators, workspace owners and users read them
   * within what their visibility allows; administrators configure how long they are kept. The caller of a read is the
   * subject of the token, never a field of a request.
   * </pre>
   */
  public static final class AuditServiceStub
      extends io.grpc.stub.AbstractAsyncStub<AuditServiceStub> {
    private AuditServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuditServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuditServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * RecordEvent stores one event. The same (service, idempotency_key) stores it once. Permission: audit:event:write.
     * </pre>
     */
    public void recordEvent(audit.v1.Audit.RecordEventRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.RecordEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRecordEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RecordEvents stores up to 500 events; each one is stored or rejected on its own. Permission: audit:event:write.
     * </pre>
     */
    public void recordEvents(audit.v1.Audit.RecordEventsRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.RecordEventsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRecordEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListEvents lists events of every visibility, newest first. Permission: audit:event:read.
     * </pre>
     */
    public void listEvents(audit.v1.Audit.ListEventsRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.ListEventsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetEvent returns one event. Permission: audit:event:read.
     * </pre>
     */
    public void getEvent(audit.v1.Audit.GetEventRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.GetEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetActionNames returns the name of every action in every language, the one list the admin app, the portal and the
     * PDF export share. Any signed-in user.
     * </pre>
     */
    public void getActionNames(audit.v1.Audit.GetActionNamesRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.GetActionNamesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetActionNamesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListMyEvents lists the security events (visibility self) of the caller, with the ip and the device. Any signed-in
     * user.
     * </pre>
     */
    public void listMyEvents(audit.v1.Audit.ListMyEventsRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.ListMyEventsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMyEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListWorkspaceEvents lists the events (visibility self or workspace) of a workspace the caller owns or administers,
     * without ip and device. NOT_FOUND for any other caller. Any signed-in user.
     * </pre>
     */
    public void listWorkspaceEvents(audit.v1.Audit.ListWorkspaceEventsRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.ListWorkspaceEventsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListWorkspaceEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetRetention returns the global retention, the one of every category and the one of every workspace that has its
     * own. Permission: audit:retention:manage.
     * </pre>
     */
    public void getRetention(audit.v1.Audit.GetRetentionRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.GetRetentionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRetentionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetRetention sets the global retention in days. Permission: audit:retention:manage.
     * </pre>
     */
    public void setRetention(audit.v1.Audit.SetRetentionRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.SetRetentionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetRetentionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetCategoryRetention sets the retention of one category. Permission: audit:retention:manage.
     * </pre>
     */
    public void setCategoryRetention(audit.v1.Audit.SetCategoryRetentionRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.SetCategoryRetentionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetCategoryRetentionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteCategoryRetention removes the retention of a category (the global one applies again). Permission:
     * audit:retention:manage.
     * </pre>
     */
    public void deleteCategoryRetention(audit.v1.Audit.DeleteCategoryRetentionRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.DeleteCategoryRetentionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteCategoryRetentionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetWorkspaceRetention sets the retention of one workspace. Permission: audit:retention:manage.
     * </pre>
     */
    public void setWorkspaceRetention(audit.v1.Audit.SetWorkspaceRetentionRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.SetWorkspaceRetentionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetWorkspaceRetentionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteWorkspaceRetention removes the retention of a workspace (its category or the global one applies again).
     * Permission: audit:retention:manage.
     * </pre>
     */
    public void deleteWorkspaceRetention(audit.v1.Audit.DeleteWorkspaceRetentionRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.DeleteWorkspaceRetentionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteWorkspaceRetentionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RunPurgeNow asks the worker to delete the expired events now. Permission: audit:retention:manage.
     * </pre>
     */
    public void runPurgeNow(audit.v1.Audit.RunPurgeNowRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.RunPurgeNowResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRunPurgeNowMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetPurgeStatus returns the state and the result of the latest purge. Permission: audit:retention:manage.
     * </pre>
     */
    public void getPurgeStatus(audit.v1.Audit.GetPurgeStatusRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.GetPurgeStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPurgeStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * StartExport queues an export and returns at once; the worker builds the file. scope ADMIN needs
     * audit:event:export, WORKSPACE the owner or admin role, ME nothing. Any signed-in user (checked per scope).
     * </pre>
     */
    public void startExport(audit.v1.Audit.StartExportRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.StartExportResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStartExportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetExportStatus returns the state of an export of the caller (an administrator sees every export). Any
     * signed-in user.
     * </pre>
     */
    public void getExportStatus(audit.v1.Audit.GetExportStatusRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.GetExportStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetExportStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListMyExports lists the exports the caller started. Any signed-in user.
     * </pre>
     */
    public void listMyExports(audit.v1.Audit.ListMyExportsRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.ListMyExportsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMyExportsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CancelExport cancels a queued or running export of the caller. Any signed-in user.
     * </pre>
     */
    public void cancelExport(audit.v1.Audit.CancelExportRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.CancelExportResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelExportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DownloadExport streams the file of a finished export of the caller. Any signed-in user.
     * </pre>
     */
    public void downloadExport(audit.v1.Audit.DownloadExportRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.DownloadExportResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getDownloadExportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * VerifyChain checks the hash chain of the stored events (and tells the first break). Permission:
     * audit:integrity:verify.
     * </pre>
     */
    public void verifyChain(audit.v1.Audit.VerifyChainRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.VerifyChainResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getVerifyChainMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AnonymizeUser removes the personal data (ip, device, user id) of a user from every event, keeping the events
     * and the chain valid. Called by identity when a user is deleted. Permission: audit:privacy:anonymize.
     * </pre>
     */
    public void anonymizeUser(audit.v1.Audit.AnonymizeUserRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.AnonymizeUserResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAnonymizeUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListAlertRules lists the alert rules. Permission: audit:alert:manage.
     * </pre>
     */
    public void listAlertRules(audit.v1.Audit.ListAlertRulesRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.ListAlertRulesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListAlertRulesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetAlertRule creates or replaces an alert rule. Permission: audit:alert:manage.
     * </pre>
     */
    public void setAlertRule(audit.v1.Audit.SetAlertRuleRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.SetAlertRuleResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetAlertRuleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteAlertRule deletes an alert rule. Permission: audit:alert:manage.
     * </pre>
     */
    public void deleteAlertRule(audit.v1.Audit.DeleteAlertRuleRequest request,
        io.grpc.stub.StreamObserver<audit.v1.Audit.DeleteAlertRuleResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteAlertRuleMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service AuditService.
   * <pre>
   * AuditService keeps an append-only record of what users, workspaces and services did. Services record events
   * (RecordEvent/RecordEvents, or the Redis Stream audit:events); administrators, workspace owners and users read them
   * within what their visibility allows; administrators configure how long they are kept. The caller of a read is the
   * subject of the token, never a field of a request.
   * </pre>
   */
  public static final class AuditServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<AuditServiceBlockingStub> {
    private AuditServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuditServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuditServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * RecordEvent stores one event. The same (service, idempotency_key) stores it once. Permission: audit:event:write.
     * </pre>
     */
    public audit.v1.Audit.RecordEventResponse recordEvent(audit.v1.Audit.RecordEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRecordEventMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RecordEvents stores up to 500 events; each one is stored or rejected on its own. Permission: audit:event:write.
     * </pre>
     */
    public audit.v1.Audit.RecordEventsResponse recordEvents(audit.v1.Audit.RecordEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRecordEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListEvents lists events of every visibility, newest first. Permission: audit:event:read.
     * </pre>
     */
    public audit.v1.Audit.ListEventsResponse listEvents(audit.v1.Audit.ListEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetEvent returns one event. Permission: audit:event:read.
     * </pre>
     */
    public audit.v1.Audit.GetEventResponse getEvent(audit.v1.Audit.GetEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetEventMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetActionNames returns the name of every action in every language, the one list the admin app, the portal and the
     * PDF export share. Any signed-in user.
     * </pre>
     */
    public audit.v1.Audit.GetActionNamesResponse getActionNames(audit.v1.Audit.GetActionNamesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetActionNamesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListMyEvents lists the security events (visibility self) of the caller, with the ip and the device. Any signed-in
     * user.
     * </pre>
     */
    public audit.v1.Audit.ListMyEventsResponse listMyEvents(audit.v1.Audit.ListMyEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMyEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListWorkspaceEvents lists the events (visibility self or workspace) of a workspace the caller owns or administers,
     * without ip and device. NOT_FOUND for any other caller. Any signed-in user.
     * </pre>
     */
    public audit.v1.Audit.ListWorkspaceEventsResponse listWorkspaceEvents(audit.v1.Audit.ListWorkspaceEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListWorkspaceEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetRetention returns the global retention, the one of every category and the one of every workspace that has its
     * own. Permission: audit:retention:manage.
     * </pre>
     */
    public audit.v1.Audit.GetRetentionResponse getRetention(audit.v1.Audit.GetRetentionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRetentionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetRetention sets the global retention in days. Permission: audit:retention:manage.
     * </pre>
     */
    public audit.v1.Audit.SetRetentionResponse setRetention(audit.v1.Audit.SetRetentionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetRetentionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetCategoryRetention sets the retention of one category. Permission: audit:retention:manage.
     * </pre>
     */
    public audit.v1.Audit.SetCategoryRetentionResponse setCategoryRetention(audit.v1.Audit.SetCategoryRetentionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetCategoryRetentionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteCategoryRetention removes the retention of a category (the global one applies again). Permission:
     * audit:retention:manage.
     * </pre>
     */
    public audit.v1.Audit.DeleteCategoryRetentionResponse deleteCategoryRetention(audit.v1.Audit.DeleteCategoryRetentionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteCategoryRetentionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetWorkspaceRetention sets the retention of one workspace. Permission: audit:retention:manage.
     * </pre>
     */
    public audit.v1.Audit.SetWorkspaceRetentionResponse setWorkspaceRetention(audit.v1.Audit.SetWorkspaceRetentionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetWorkspaceRetentionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteWorkspaceRetention removes the retention of a workspace (its category or the global one applies again).
     * Permission: audit:retention:manage.
     * </pre>
     */
    public audit.v1.Audit.DeleteWorkspaceRetentionResponse deleteWorkspaceRetention(audit.v1.Audit.DeleteWorkspaceRetentionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteWorkspaceRetentionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RunPurgeNow asks the worker to delete the expired events now. Permission: audit:retention:manage.
     * </pre>
     */
    public audit.v1.Audit.RunPurgeNowResponse runPurgeNow(audit.v1.Audit.RunPurgeNowRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRunPurgeNowMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetPurgeStatus returns the state and the result of the latest purge. Permission: audit:retention:manage.
     * </pre>
     */
    public audit.v1.Audit.GetPurgeStatusResponse getPurgeStatus(audit.v1.Audit.GetPurgeStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPurgeStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * StartExport queues an export and returns at once; the worker builds the file. scope ADMIN needs
     * audit:event:export, WORKSPACE the owner or admin role, ME nothing. Any signed-in user (checked per scope).
     * </pre>
     */
    public audit.v1.Audit.StartExportResponse startExport(audit.v1.Audit.StartExportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStartExportMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetExportStatus returns the state of an export of the caller (an administrator sees every export). Any
     * signed-in user.
     * </pre>
     */
    public audit.v1.Audit.GetExportStatusResponse getExportStatus(audit.v1.Audit.GetExportStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetExportStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListMyExports lists the exports the caller started. Any signed-in user.
     * </pre>
     */
    public audit.v1.Audit.ListMyExportsResponse listMyExports(audit.v1.Audit.ListMyExportsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMyExportsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CancelExport cancels a queued or running export of the caller. Any signed-in user.
     * </pre>
     */
    public audit.v1.Audit.CancelExportResponse cancelExport(audit.v1.Audit.CancelExportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelExportMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DownloadExport streams the file of a finished export of the caller. Any signed-in user.
     * </pre>
     */
    public java.util.Iterator<audit.v1.Audit.DownloadExportResponse> downloadExport(
        audit.v1.Audit.DownloadExportRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getDownloadExportMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * VerifyChain checks the hash chain of the stored events (and tells the first break). Permission:
     * audit:integrity:verify.
     * </pre>
     */
    public audit.v1.Audit.VerifyChainResponse verifyChain(audit.v1.Audit.VerifyChainRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getVerifyChainMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AnonymizeUser removes the personal data (ip, device, user id) of a user from every event, keeping the events
     * and the chain valid. Called by identity when a user is deleted. Permission: audit:privacy:anonymize.
     * </pre>
     */
    public audit.v1.Audit.AnonymizeUserResponse anonymizeUser(audit.v1.Audit.AnonymizeUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAnonymizeUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListAlertRules lists the alert rules. Permission: audit:alert:manage.
     * </pre>
     */
    public audit.v1.Audit.ListAlertRulesResponse listAlertRules(audit.v1.Audit.ListAlertRulesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListAlertRulesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetAlertRule creates or replaces an alert rule. Permission: audit:alert:manage.
     * </pre>
     */
    public audit.v1.Audit.SetAlertRuleResponse setAlertRule(audit.v1.Audit.SetAlertRuleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetAlertRuleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteAlertRule deletes an alert rule. Permission: audit:alert:manage.
     * </pre>
     */
    public audit.v1.Audit.DeleteAlertRuleResponse deleteAlertRule(audit.v1.Audit.DeleteAlertRuleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteAlertRuleMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service AuditService.
   * <pre>
   * AuditService keeps an append-only record of what users, workspaces and services did. Services record events
   * (RecordEvent/RecordEvents, or the Redis Stream audit:events); administrators, workspace owners and users read them
   * within what their visibility allows; administrators configure how long they are kept. The caller of a read is the
   * subject of the token, never a field of a request.
   * </pre>
   */
  public static final class AuditServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<AuditServiceFutureStub> {
    private AuditServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuditServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuditServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * RecordEvent stores one event. The same (service, idempotency_key) stores it once. Permission: audit:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.RecordEventResponse> recordEvent(
        audit.v1.Audit.RecordEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRecordEventMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RecordEvents stores up to 500 events; each one is stored or rejected on its own. Permission: audit:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.RecordEventsResponse> recordEvents(
        audit.v1.Audit.RecordEventsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRecordEventsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListEvents lists events of every visibility, newest first. Permission: audit:event:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.ListEventsResponse> listEvents(
        audit.v1.Audit.ListEventsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListEventsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetEvent returns one event. Permission: audit:event:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.GetEventResponse> getEvent(
        audit.v1.Audit.GetEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetEventMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetActionNames returns the name of every action in every language, the one list the admin app, the portal and the
     * PDF export share. Any signed-in user.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.GetActionNamesResponse> getActionNames(
        audit.v1.Audit.GetActionNamesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetActionNamesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListMyEvents lists the security events (visibility self) of the caller, with the ip and the device. Any signed-in
     * user.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.ListMyEventsResponse> listMyEvents(
        audit.v1.Audit.ListMyEventsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMyEventsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListWorkspaceEvents lists the events (visibility self or workspace) of a workspace the caller owns or administers,
     * without ip and device. NOT_FOUND for any other caller. Any signed-in user.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.ListWorkspaceEventsResponse> listWorkspaceEvents(
        audit.v1.Audit.ListWorkspaceEventsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListWorkspaceEventsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetRetention returns the global retention, the one of every category and the one of every workspace that has its
     * own. Permission: audit:retention:manage.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.GetRetentionResponse> getRetention(
        audit.v1.Audit.GetRetentionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRetentionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetRetention sets the global retention in days. Permission: audit:retention:manage.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.SetRetentionResponse> setRetention(
        audit.v1.Audit.SetRetentionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetRetentionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetCategoryRetention sets the retention of one category. Permission: audit:retention:manage.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.SetCategoryRetentionResponse> setCategoryRetention(
        audit.v1.Audit.SetCategoryRetentionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetCategoryRetentionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteCategoryRetention removes the retention of a category (the global one applies again). Permission:
     * audit:retention:manage.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.DeleteCategoryRetentionResponse> deleteCategoryRetention(
        audit.v1.Audit.DeleteCategoryRetentionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteCategoryRetentionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetWorkspaceRetention sets the retention of one workspace. Permission: audit:retention:manage.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.SetWorkspaceRetentionResponse> setWorkspaceRetention(
        audit.v1.Audit.SetWorkspaceRetentionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetWorkspaceRetentionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteWorkspaceRetention removes the retention of a workspace (its category or the global one applies again).
     * Permission: audit:retention:manage.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.DeleteWorkspaceRetentionResponse> deleteWorkspaceRetention(
        audit.v1.Audit.DeleteWorkspaceRetentionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteWorkspaceRetentionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RunPurgeNow asks the worker to delete the expired events now. Permission: audit:retention:manage.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.RunPurgeNowResponse> runPurgeNow(
        audit.v1.Audit.RunPurgeNowRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRunPurgeNowMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetPurgeStatus returns the state and the result of the latest purge. Permission: audit:retention:manage.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.GetPurgeStatusResponse> getPurgeStatus(
        audit.v1.Audit.GetPurgeStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPurgeStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * StartExport queues an export and returns at once; the worker builds the file. scope ADMIN needs
     * audit:event:export, WORKSPACE the owner or admin role, ME nothing. Any signed-in user (checked per scope).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.StartExportResponse> startExport(
        audit.v1.Audit.StartExportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStartExportMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetExportStatus returns the state of an export of the caller (an administrator sees every export). Any
     * signed-in user.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.GetExportStatusResponse> getExportStatus(
        audit.v1.Audit.GetExportStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetExportStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListMyExports lists the exports the caller started. Any signed-in user.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.ListMyExportsResponse> listMyExports(
        audit.v1.Audit.ListMyExportsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMyExportsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CancelExport cancels a queued or running export of the caller. Any signed-in user.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.CancelExportResponse> cancelExport(
        audit.v1.Audit.CancelExportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelExportMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * VerifyChain checks the hash chain of the stored events (and tells the first break). Permission:
     * audit:integrity:verify.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.VerifyChainResponse> verifyChain(
        audit.v1.Audit.VerifyChainRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getVerifyChainMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AnonymizeUser removes the personal data (ip, device, user id) of a user from every event, keeping the events
     * and the chain valid. Called by identity when a user is deleted. Permission: audit:privacy:anonymize.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.AnonymizeUserResponse> anonymizeUser(
        audit.v1.Audit.AnonymizeUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAnonymizeUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListAlertRules lists the alert rules. Permission: audit:alert:manage.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.ListAlertRulesResponse> listAlertRules(
        audit.v1.Audit.ListAlertRulesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListAlertRulesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetAlertRule creates or replaces an alert rule. Permission: audit:alert:manage.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.SetAlertRuleResponse> setAlertRule(
        audit.v1.Audit.SetAlertRuleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetAlertRuleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteAlertRule deletes an alert rule. Permission: audit:alert:manage.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<audit.v1.Audit.DeleteAlertRuleResponse> deleteAlertRule(
        audit.v1.Audit.DeleteAlertRuleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteAlertRuleMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_RECORD_EVENT = 0;
  private static final int METHODID_RECORD_EVENTS = 1;
  private static final int METHODID_LIST_EVENTS = 2;
  private static final int METHODID_GET_EVENT = 3;
  private static final int METHODID_GET_ACTION_NAMES = 4;
  private static final int METHODID_LIST_MY_EVENTS = 5;
  private static final int METHODID_LIST_WORKSPACE_EVENTS = 6;
  private static final int METHODID_GET_RETENTION = 7;
  private static final int METHODID_SET_RETENTION = 8;
  private static final int METHODID_SET_CATEGORY_RETENTION = 9;
  private static final int METHODID_DELETE_CATEGORY_RETENTION = 10;
  private static final int METHODID_SET_WORKSPACE_RETENTION = 11;
  private static final int METHODID_DELETE_WORKSPACE_RETENTION = 12;
  private static final int METHODID_RUN_PURGE_NOW = 13;
  private static final int METHODID_GET_PURGE_STATUS = 14;
  private static final int METHODID_START_EXPORT = 15;
  private static final int METHODID_GET_EXPORT_STATUS = 16;
  private static final int METHODID_LIST_MY_EXPORTS = 17;
  private static final int METHODID_CANCEL_EXPORT = 18;
  private static final int METHODID_DOWNLOAD_EXPORT = 19;
  private static final int METHODID_VERIFY_CHAIN = 20;
  private static final int METHODID_ANONYMIZE_USER = 21;
  private static final int METHODID_LIST_ALERT_RULES = 22;
  private static final int METHODID_SET_ALERT_RULE = 23;
  private static final int METHODID_DELETE_ALERT_RULE = 24;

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
        case METHODID_RECORD_EVENT:
          serviceImpl.recordEvent((audit.v1.Audit.RecordEventRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.RecordEventResponse>) responseObserver);
          break;
        case METHODID_RECORD_EVENTS:
          serviceImpl.recordEvents((audit.v1.Audit.RecordEventsRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.RecordEventsResponse>) responseObserver);
          break;
        case METHODID_LIST_EVENTS:
          serviceImpl.listEvents((audit.v1.Audit.ListEventsRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.ListEventsResponse>) responseObserver);
          break;
        case METHODID_GET_EVENT:
          serviceImpl.getEvent((audit.v1.Audit.GetEventRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.GetEventResponse>) responseObserver);
          break;
        case METHODID_GET_ACTION_NAMES:
          serviceImpl.getActionNames((audit.v1.Audit.GetActionNamesRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.GetActionNamesResponse>) responseObserver);
          break;
        case METHODID_LIST_MY_EVENTS:
          serviceImpl.listMyEvents((audit.v1.Audit.ListMyEventsRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.ListMyEventsResponse>) responseObserver);
          break;
        case METHODID_LIST_WORKSPACE_EVENTS:
          serviceImpl.listWorkspaceEvents((audit.v1.Audit.ListWorkspaceEventsRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.ListWorkspaceEventsResponse>) responseObserver);
          break;
        case METHODID_GET_RETENTION:
          serviceImpl.getRetention((audit.v1.Audit.GetRetentionRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.GetRetentionResponse>) responseObserver);
          break;
        case METHODID_SET_RETENTION:
          serviceImpl.setRetention((audit.v1.Audit.SetRetentionRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.SetRetentionResponse>) responseObserver);
          break;
        case METHODID_SET_CATEGORY_RETENTION:
          serviceImpl.setCategoryRetention((audit.v1.Audit.SetCategoryRetentionRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.SetCategoryRetentionResponse>) responseObserver);
          break;
        case METHODID_DELETE_CATEGORY_RETENTION:
          serviceImpl.deleteCategoryRetention((audit.v1.Audit.DeleteCategoryRetentionRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.DeleteCategoryRetentionResponse>) responseObserver);
          break;
        case METHODID_SET_WORKSPACE_RETENTION:
          serviceImpl.setWorkspaceRetention((audit.v1.Audit.SetWorkspaceRetentionRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.SetWorkspaceRetentionResponse>) responseObserver);
          break;
        case METHODID_DELETE_WORKSPACE_RETENTION:
          serviceImpl.deleteWorkspaceRetention((audit.v1.Audit.DeleteWorkspaceRetentionRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.DeleteWorkspaceRetentionResponse>) responseObserver);
          break;
        case METHODID_RUN_PURGE_NOW:
          serviceImpl.runPurgeNow((audit.v1.Audit.RunPurgeNowRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.RunPurgeNowResponse>) responseObserver);
          break;
        case METHODID_GET_PURGE_STATUS:
          serviceImpl.getPurgeStatus((audit.v1.Audit.GetPurgeStatusRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.GetPurgeStatusResponse>) responseObserver);
          break;
        case METHODID_START_EXPORT:
          serviceImpl.startExport((audit.v1.Audit.StartExportRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.StartExportResponse>) responseObserver);
          break;
        case METHODID_GET_EXPORT_STATUS:
          serviceImpl.getExportStatus((audit.v1.Audit.GetExportStatusRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.GetExportStatusResponse>) responseObserver);
          break;
        case METHODID_LIST_MY_EXPORTS:
          serviceImpl.listMyExports((audit.v1.Audit.ListMyExportsRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.ListMyExportsResponse>) responseObserver);
          break;
        case METHODID_CANCEL_EXPORT:
          serviceImpl.cancelExport((audit.v1.Audit.CancelExportRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.CancelExportResponse>) responseObserver);
          break;
        case METHODID_DOWNLOAD_EXPORT:
          serviceImpl.downloadExport((audit.v1.Audit.DownloadExportRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.DownloadExportResponse>) responseObserver);
          break;
        case METHODID_VERIFY_CHAIN:
          serviceImpl.verifyChain((audit.v1.Audit.VerifyChainRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.VerifyChainResponse>) responseObserver);
          break;
        case METHODID_ANONYMIZE_USER:
          serviceImpl.anonymizeUser((audit.v1.Audit.AnonymizeUserRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.AnonymizeUserResponse>) responseObserver);
          break;
        case METHODID_LIST_ALERT_RULES:
          serviceImpl.listAlertRules((audit.v1.Audit.ListAlertRulesRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.ListAlertRulesResponse>) responseObserver);
          break;
        case METHODID_SET_ALERT_RULE:
          serviceImpl.setAlertRule((audit.v1.Audit.SetAlertRuleRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.SetAlertRuleResponse>) responseObserver);
          break;
        case METHODID_DELETE_ALERT_RULE:
          serviceImpl.deleteAlertRule((audit.v1.Audit.DeleteAlertRuleRequest) request,
              (io.grpc.stub.StreamObserver<audit.v1.Audit.DeleteAlertRuleResponse>) responseObserver);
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
          getRecordEventMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.RecordEventRequest,
              audit.v1.Audit.RecordEventResponse>(
                service, METHODID_RECORD_EVENT)))
        .addMethod(
          getRecordEventsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.RecordEventsRequest,
              audit.v1.Audit.RecordEventsResponse>(
                service, METHODID_RECORD_EVENTS)))
        .addMethod(
          getListEventsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.ListEventsRequest,
              audit.v1.Audit.ListEventsResponse>(
                service, METHODID_LIST_EVENTS)))
        .addMethod(
          getGetEventMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.GetEventRequest,
              audit.v1.Audit.GetEventResponse>(
                service, METHODID_GET_EVENT)))
        .addMethod(
          getGetActionNamesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.GetActionNamesRequest,
              audit.v1.Audit.GetActionNamesResponse>(
                service, METHODID_GET_ACTION_NAMES)))
        .addMethod(
          getListMyEventsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.ListMyEventsRequest,
              audit.v1.Audit.ListMyEventsResponse>(
                service, METHODID_LIST_MY_EVENTS)))
        .addMethod(
          getListWorkspaceEventsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.ListWorkspaceEventsRequest,
              audit.v1.Audit.ListWorkspaceEventsResponse>(
                service, METHODID_LIST_WORKSPACE_EVENTS)))
        .addMethod(
          getGetRetentionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.GetRetentionRequest,
              audit.v1.Audit.GetRetentionResponse>(
                service, METHODID_GET_RETENTION)))
        .addMethod(
          getSetRetentionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.SetRetentionRequest,
              audit.v1.Audit.SetRetentionResponse>(
                service, METHODID_SET_RETENTION)))
        .addMethod(
          getSetCategoryRetentionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.SetCategoryRetentionRequest,
              audit.v1.Audit.SetCategoryRetentionResponse>(
                service, METHODID_SET_CATEGORY_RETENTION)))
        .addMethod(
          getDeleteCategoryRetentionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.DeleteCategoryRetentionRequest,
              audit.v1.Audit.DeleteCategoryRetentionResponse>(
                service, METHODID_DELETE_CATEGORY_RETENTION)))
        .addMethod(
          getSetWorkspaceRetentionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.SetWorkspaceRetentionRequest,
              audit.v1.Audit.SetWorkspaceRetentionResponse>(
                service, METHODID_SET_WORKSPACE_RETENTION)))
        .addMethod(
          getDeleteWorkspaceRetentionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.DeleteWorkspaceRetentionRequest,
              audit.v1.Audit.DeleteWorkspaceRetentionResponse>(
                service, METHODID_DELETE_WORKSPACE_RETENTION)))
        .addMethod(
          getRunPurgeNowMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.RunPurgeNowRequest,
              audit.v1.Audit.RunPurgeNowResponse>(
                service, METHODID_RUN_PURGE_NOW)))
        .addMethod(
          getGetPurgeStatusMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.GetPurgeStatusRequest,
              audit.v1.Audit.GetPurgeStatusResponse>(
                service, METHODID_GET_PURGE_STATUS)))
        .addMethod(
          getStartExportMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.StartExportRequest,
              audit.v1.Audit.StartExportResponse>(
                service, METHODID_START_EXPORT)))
        .addMethod(
          getGetExportStatusMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.GetExportStatusRequest,
              audit.v1.Audit.GetExportStatusResponse>(
                service, METHODID_GET_EXPORT_STATUS)))
        .addMethod(
          getListMyExportsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.ListMyExportsRequest,
              audit.v1.Audit.ListMyExportsResponse>(
                service, METHODID_LIST_MY_EXPORTS)))
        .addMethod(
          getCancelExportMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.CancelExportRequest,
              audit.v1.Audit.CancelExportResponse>(
                service, METHODID_CANCEL_EXPORT)))
        .addMethod(
          getDownloadExportMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              audit.v1.Audit.DownloadExportRequest,
              audit.v1.Audit.DownloadExportResponse>(
                service, METHODID_DOWNLOAD_EXPORT)))
        .addMethod(
          getVerifyChainMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.VerifyChainRequest,
              audit.v1.Audit.VerifyChainResponse>(
                service, METHODID_VERIFY_CHAIN)))
        .addMethod(
          getAnonymizeUserMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.AnonymizeUserRequest,
              audit.v1.Audit.AnonymizeUserResponse>(
                service, METHODID_ANONYMIZE_USER)))
        .addMethod(
          getListAlertRulesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.ListAlertRulesRequest,
              audit.v1.Audit.ListAlertRulesResponse>(
                service, METHODID_LIST_ALERT_RULES)))
        .addMethod(
          getSetAlertRuleMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.SetAlertRuleRequest,
              audit.v1.Audit.SetAlertRuleResponse>(
                service, METHODID_SET_ALERT_RULE)))
        .addMethod(
          getDeleteAlertRuleMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              audit.v1.Audit.DeleteAlertRuleRequest,
              audit.v1.Audit.DeleteAlertRuleResponse>(
                service, METHODID_DELETE_ALERT_RULE)))
        .build();
  }

  private static abstract class AuditServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AuditServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return audit.v1.Audit.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AuditService");
    }
  }

  private static final class AuditServiceFileDescriptorSupplier
      extends AuditServiceBaseDescriptorSupplier {
    AuditServiceFileDescriptorSupplier() {}
  }

  private static final class AuditServiceMethodDescriptorSupplier
      extends AuditServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    AuditServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (AuditServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AuditServiceFileDescriptorSupplier())
              .addMethod(getRecordEventMethod())
              .addMethod(getRecordEventsMethod())
              .addMethod(getListEventsMethod())
              .addMethod(getGetEventMethod())
              .addMethod(getGetActionNamesMethod())
              .addMethod(getListMyEventsMethod())
              .addMethod(getListWorkspaceEventsMethod())
              .addMethod(getGetRetentionMethod())
              .addMethod(getSetRetentionMethod())
              .addMethod(getSetCategoryRetentionMethod())
              .addMethod(getDeleteCategoryRetentionMethod())
              .addMethod(getSetWorkspaceRetentionMethod())
              .addMethod(getDeleteWorkspaceRetentionMethod())
              .addMethod(getRunPurgeNowMethod())
              .addMethod(getGetPurgeStatusMethod())
              .addMethod(getStartExportMethod())
              .addMethod(getGetExportStatusMethod())
              .addMethod(getListMyExportsMethod())
              .addMethod(getCancelExportMethod())
              .addMethod(getDownloadExportMethod())
              .addMethod(getVerifyChainMethod())
              .addMethod(getAnonymizeUserMethod())
              .addMethod(getListAlertRulesMethod())
              .addMethod(getSetAlertRuleMethod())
              .addMethod(getDeleteAlertRuleMethod())
              .build();
        }
      }
    }
    return result;
  }
}
