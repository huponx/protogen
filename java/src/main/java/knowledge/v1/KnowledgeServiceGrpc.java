package knowledge.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * KnowledgeService is the personal knowledge base: notes, documents, web pages and books (a reference to a book of the
 * library service) in one library, with tags and collections. Everything belongs to a workspace (the personal one or a
 * family); every request names a workspace_id and the service checks the membership with the workspace service: a
 * caller who is not a member gets NOT_FOUND, as if the workspace did not exist. A workspace member may read and write
 * every item of the workspace (there is no viewer role yet).
 * Safety contract of the writes: the Create calls carry the id (a UUID made by the client) and are idempotent on it;
 * UpdateItem carries a required expected_version (ABORTED with reason VERSION_CONFLICT when stale). Errors carry a stable
 * `reason` (see reasons.json).
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: knowledge/v1/knowledge.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class KnowledgeServiceGrpc {

  private KnowledgeServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "knowledge.v1.KnowledgeService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListItemsRequest,
      knowledge.v1.Knowledge.ListItemsResponse> getListItemsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListItems",
      requestType = knowledge.v1.Knowledge.ListItemsRequest.class,
      responseType = knowledge.v1.Knowledge.ListItemsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListItemsRequest,
      knowledge.v1.Knowledge.ListItemsResponse> getListItemsMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListItemsRequest, knowledge.v1.Knowledge.ListItemsResponse> getListItemsMethod;
    if ((getListItemsMethod = KnowledgeServiceGrpc.getListItemsMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getListItemsMethod = KnowledgeServiceGrpc.getListItemsMethod) == null) {
          KnowledgeServiceGrpc.getListItemsMethod = getListItemsMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.ListItemsRequest, knowledge.v1.Knowledge.ListItemsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListItems"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListItemsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListItemsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("ListItems"))
              .build();
        }
      }
    }
    return getListItemsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetItemRequest,
      knowledge.v1.Knowledge.GetItemResponse> getGetItemMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetItem",
      requestType = knowledge.v1.Knowledge.GetItemRequest.class,
      responseType = knowledge.v1.Knowledge.GetItemResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetItemRequest,
      knowledge.v1.Knowledge.GetItemResponse> getGetItemMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetItemRequest, knowledge.v1.Knowledge.GetItemResponse> getGetItemMethod;
    if ((getGetItemMethod = KnowledgeServiceGrpc.getGetItemMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getGetItemMethod = KnowledgeServiceGrpc.getGetItemMethod) == null) {
          KnowledgeServiceGrpc.getGetItemMethod = getGetItemMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.GetItemRequest, knowledge.v1.Knowledge.GetItemResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetItem"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetItemRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetItemResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("GetItem"))
              .build();
        }
      }
    }
    return getGetItemMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.CreateItemRequest,
      knowledge.v1.Knowledge.CreateItemResponse> getCreateItemMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateItem",
      requestType = knowledge.v1.Knowledge.CreateItemRequest.class,
      responseType = knowledge.v1.Knowledge.CreateItemResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.CreateItemRequest,
      knowledge.v1.Knowledge.CreateItemResponse> getCreateItemMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.CreateItemRequest, knowledge.v1.Knowledge.CreateItemResponse> getCreateItemMethod;
    if ((getCreateItemMethod = KnowledgeServiceGrpc.getCreateItemMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getCreateItemMethod = KnowledgeServiceGrpc.getCreateItemMethod) == null) {
          KnowledgeServiceGrpc.getCreateItemMethod = getCreateItemMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.CreateItemRequest, knowledge.v1.Knowledge.CreateItemResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateItem"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.CreateItemRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.CreateItemResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("CreateItem"))
              .build();
        }
      }
    }
    return getCreateItemMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UpdateItemRequest,
      knowledge.v1.Knowledge.UpdateItemResponse> getUpdateItemMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateItem",
      requestType = knowledge.v1.Knowledge.UpdateItemRequest.class,
      responseType = knowledge.v1.Knowledge.UpdateItemResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UpdateItemRequest,
      knowledge.v1.Knowledge.UpdateItemResponse> getUpdateItemMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UpdateItemRequest, knowledge.v1.Knowledge.UpdateItemResponse> getUpdateItemMethod;
    if ((getUpdateItemMethod = KnowledgeServiceGrpc.getUpdateItemMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getUpdateItemMethod = KnowledgeServiceGrpc.getUpdateItemMethod) == null) {
          KnowledgeServiceGrpc.getUpdateItemMethod = getUpdateItemMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.UpdateItemRequest, knowledge.v1.Knowledge.UpdateItemResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateItem"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.UpdateItemRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.UpdateItemResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("UpdateItem"))
              .build();
        }
      }
    }
    return getUpdateItemMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteItemRequest,
      knowledge.v1.Knowledge.DeleteItemResponse> getDeleteItemMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteItem",
      requestType = knowledge.v1.Knowledge.DeleteItemRequest.class,
      responseType = knowledge.v1.Knowledge.DeleteItemResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteItemRequest,
      knowledge.v1.Knowledge.DeleteItemResponse> getDeleteItemMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteItemRequest, knowledge.v1.Knowledge.DeleteItemResponse> getDeleteItemMethod;
    if ((getDeleteItemMethod = KnowledgeServiceGrpc.getDeleteItemMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getDeleteItemMethod = KnowledgeServiceGrpc.getDeleteItemMethod) == null) {
          KnowledgeServiceGrpc.getDeleteItemMethod = getDeleteItemMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.DeleteItemRequest, knowledge.v1.Knowledge.DeleteItemResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteItem"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.DeleteItemRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.DeleteItemResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("DeleteItem"))
              .build();
        }
      }
    }
    return getDeleteItemMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RestoreItemRequest,
      knowledge.v1.Knowledge.RestoreItemResponse> getRestoreItemMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RestoreItem",
      requestType = knowledge.v1.Knowledge.RestoreItemRequest.class,
      responseType = knowledge.v1.Knowledge.RestoreItemResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RestoreItemRequest,
      knowledge.v1.Knowledge.RestoreItemResponse> getRestoreItemMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RestoreItemRequest, knowledge.v1.Knowledge.RestoreItemResponse> getRestoreItemMethod;
    if ((getRestoreItemMethod = KnowledgeServiceGrpc.getRestoreItemMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getRestoreItemMethod = KnowledgeServiceGrpc.getRestoreItemMethod) == null) {
          KnowledgeServiceGrpc.getRestoreItemMethod = getRestoreItemMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.RestoreItemRequest, knowledge.v1.Knowledge.RestoreItemResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RestoreItem"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.RestoreItemRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.RestoreItemResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("RestoreItem"))
              .build();
        }
      }
    }
    return getRestoreItemMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListTagsRequest,
      knowledge.v1.Knowledge.ListTagsResponse> getListTagsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListTags",
      requestType = knowledge.v1.Knowledge.ListTagsRequest.class,
      responseType = knowledge.v1.Knowledge.ListTagsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListTagsRequest,
      knowledge.v1.Knowledge.ListTagsResponse> getListTagsMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListTagsRequest, knowledge.v1.Knowledge.ListTagsResponse> getListTagsMethod;
    if ((getListTagsMethod = KnowledgeServiceGrpc.getListTagsMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getListTagsMethod = KnowledgeServiceGrpc.getListTagsMethod) == null) {
          KnowledgeServiceGrpc.getListTagsMethod = getListTagsMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.ListTagsRequest, knowledge.v1.Knowledge.ListTagsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListTags"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListTagsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListTagsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("ListTags"))
              .build();
        }
      }
    }
    return getListTagsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.CreateTagRequest,
      knowledge.v1.Knowledge.CreateTagResponse> getCreateTagMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTag",
      requestType = knowledge.v1.Knowledge.CreateTagRequest.class,
      responseType = knowledge.v1.Knowledge.CreateTagResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.CreateTagRequest,
      knowledge.v1.Knowledge.CreateTagResponse> getCreateTagMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.CreateTagRequest, knowledge.v1.Knowledge.CreateTagResponse> getCreateTagMethod;
    if ((getCreateTagMethod = KnowledgeServiceGrpc.getCreateTagMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getCreateTagMethod = KnowledgeServiceGrpc.getCreateTagMethod) == null) {
          KnowledgeServiceGrpc.getCreateTagMethod = getCreateTagMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.CreateTagRequest, knowledge.v1.Knowledge.CreateTagResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTag"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.CreateTagRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.CreateTagResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("CreateTag"))
              .build();
        }
      }
    }
    return getCreateTagMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UpdateTagRequest,
      knowledge.v1.Knowledge.UpdateTagResponse> getUpdateTagMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTag",
      requestType = knowledge.v1.Knowledge.UpdateTagRequest.class,
      responseType = knowledge.v1.Knowledge.UpdateTagResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UpdateTagRequest,
      knowledge.v1.Knowledge.UpdateTagResponse> getUpdateTagMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UpdateTagRequest, knowledge.v1.Knowledge.UpdateTagResponse> getUpdateTagMethod;
    if ((getUpdateTagMethod = KnowledgeServiceGrpc.getUpdateTagMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getUpdateTagMethod = KnowledgeServiceGrpc.getUpdateTagMethod) == null) {
          KnowledgeServiceGrpc.getUpdateTagMethod = getUpdateTagMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.UpdateTagRequest, knowledge.v1.Knowledge.UpdateTagResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTag"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.UpdateTagRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.UpdateTagResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("UpdateTag"))
              .build();
        }
      }
    }
    return getUpdateTagMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteTagRequest,
      knowledge.v1.Knowledge.DeleteTagResponse> getDeleteTagMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteTag",
      requestType = knowledge.v1.Knowledge.DeleteTagRequest.class,
      responseType = knowledge.v1.Knowledge.DeleteTagResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteTagRequest,
      knowledge.v1.Knowledge.DeleteTagResponse> getDeleteTagMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteTagRequest, knowledge.v1.Knowledge.DeleteTagResponse> getDeleteTagMethod;
    if ((getDeleteTagMethod = KnowledgeServiceGrpc.getDeleteTagMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getDeleteTagMethod = KnowledgeServiceGrpc.getDeleteTagMethod) == null) {
          KnowledgeServiceGrpc.getDeleteTagMethod = getDeleteTagMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.DeleteTagRequest, knowledge.v1.Knowledge.DeleteTagResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteTag"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.DeleteTagRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.DeleteTagResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("DeleteTag"))
              .build();
        }
      }
    }
    return getDeleteTagMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListCollectionsRequest,
      knowledge.v1.Knowledge.ListCollectionsResponse> getListCollectionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListCollections",
      requestType = knowledge.v1.Knowledge.ListCollectionsRequest.class,
      responseType = knowledge.v1.Knowledge.ListCollectionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListCollectionsRequest,
      knowledge.v1.Knowledge.ListCollectionsResponse> getListCollectionsMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListCollectionsRequest, knowledge.v1.Knowledge.ListCollectionsResponse> getListCollectionsMethod;
    if ((getListCollectionsMethod = KnowledgeServiceGrpc.getListCollectionsMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getListCollectionsMethod = KnowledgeServiceGrpc.getListCollectionsMethod) == null) {
          KnowledgeServiceGrpc.getListCollectionsMethod = getListCollectionsMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.ListCollectionsRequest, knowledge.v1.Knowledge.ListCollectionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListCollections"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListCollectionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListCollectionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("ListCollections"))
              .build();
        }
      }
    }
    return getListCollectionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.CreateCollectionRequest,
      knowledge.v1.Knowledge.CreateCollectionResponse> getCreateCollectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateCollection",
      requestType = knowledge.v1.Knowledge.CreateCollectionRequest.class,
      responseType = knowledge.v1.Knowledge.CreateCollectionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.CreateCollectionRequest,
      knowledge.v1.Knowledge.CreateCollectionResponse> getCreateCollectionMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.CreateCollectionRequest, knowledge.v1.Knowledge.CreateCollectionResponse> getCreateCollectionMethod;
    if ((getCreateCollectionMethod = KnowledgeServiceGrpc.getCreateCollectionMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getCreateCollectionMethod = KnowledgeServiceGrpc.getCreateCollectionMethod) == null) {
          KnowledgeServiceGrpc.getCreateCollectionMethod = getCreateCollectionMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.CreateCollectionRequest, knowledge.v1.Knowledge.CreateCollectionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateCollection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.CreateCollectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.CreateCollectionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("CreateCollection"))
              .build();
        }
      }
    }
    return getCreateCollectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UpdateCollectionRequest,
      knowledge.v1.Knowledge.UpdateCollectionResponse> getUpdateCollectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateCollection",
      requestType = knowledge.v1.Knowledge.UpdateCollectionRequest.class,
      responseType = knowledge.v1.Knowledge.UpdateCollectionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UpdateCollectionRequest,
      knowledge.v1.Knowledge.UpdateCollectionResponse> getUpdateCollectionMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UpdateCollectionRequest, knowledge.v1.Knowledge.UpdateCollectionResponse> getUpdateCollectionMethod;
    if ((getUpdateCollectionMethod = KnowledgeServiceGrpc.getUpdateCollectionMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getUpdateCollectionMethod = KnowledgeServiceGrpc.getUpdateCollectionMethod) == null) {
          KnowledgeServiceGrpc.getUpdateCollectionMethod = getUpdateCollectionMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.UpdateCollectionRequest, knowledge.v1.Knowledge.UpdateCollectionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateCollection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.UpdateCollectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.UpdateCollectionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("UpdateCollection"))
              .build();
        }
      }
    }
    return getUpdateCollectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteCollectionRequest,
      knowledge.v1.Knowledge.DeleteCollectionResponse> getDeleteCollectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteCollection",
      requestType = knowledge.v1.Knowledge.DeleteCollectionRequest.class,
      responseType = knowledge.v1.Knowledge.DeleteCollectionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteCollectionRequest,
      knowledge.v1.Knowledge.DeleteCollectionResponse> getDeleteCollectionMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteCollectionRequest, knowledge.v1.Knowledge.DeleteCollectionResponse> getDeleteCollectionMethod;
    if ((getDeleteCollectionMethod = KnowledgeServiceGrpc.getDeleteCollectionMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getDeleteCollectionMethod = KnowledgeServiceGrpc.getDeleteCollectionMethod) == null) {
          KnowledgeServiceGrpc.getDeleteCollectionMethod = getDeleteCollectionMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.DeleteCollectionRequest, knowledge.v1.Knowledge.DeleteCollectionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteCollection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.DeleteCollectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.DeleteCollectionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("DeleteCollection"))
              .build();
        }
      }
    }
    return getDeleteCollectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SetItemCollectionsRequest,
      knowledge.v1.Knowledge.SetItemCollectionsResponse> getSetItemCollectionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetItemCollections",
      requestType = knowledge.v1.Knowledge.SetItemCollectionsRequest.class,
      responseType = knowledge.v1.Knowledge.SetItemCollectionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SetItemCollectionsRequest,
      knowledge.v1.Knowledge.SetItemCollectionsResponse> getSetItemCollectionsMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SetItemCollectionsRequest, knowledge.v1.Knowledge.SetItemCollectionsResponse> getSetItemCollectionsMethod;
    if ((getSetItemCollectionsMethod = KnowledgeServiceGrpc.getSetItemCollectionsMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getSetItemCollectionsMethod = KnowledgeServiceGrpc.getSetItemCollectionsMethod) == null) {
          KnowledgeServiceGrpc.getSetItemCollectionsMethod = getSetItemCollectionsMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.SetItemCollectionsRequest, knowledge.v1.Knowledge.SetItemCollectionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetItemCollections"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SetItemCollectionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SetItemCollectionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("SetItemCollections"))
              .build();
        }
      }
    }
    return getSetItemCollectionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RegisterDeviceRequest,
      knowledge.v1.Knowledge.RegisterDeviceResponse> getRegisterDeviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RegisterDevice",
      requestType = knowledge.v1.Knowledge.RegisterDeviceRequest.class,
      responseType = knowledge.v1.Knowledge.RegisterDeviceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RegisterDeviceRequest,
      knowledge.v1.Knowledge.RegisterDeviceResponse> getRegisterDeviceMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RegisterDeviceRequest, knowledge.v1.Knowledge.RegisterDeviceResponse> getRegisterDeviceMethod;
    if ((getRegisterDeviceMethod = KnowledgeServiceGrpc.getRegisterDeviceMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getRegisterDeviceMethod = KnowledgeServiceGrpc.getRegisterDeviceMethod) == null) {
          KnowledgeServiceGrpc.getRegisterDeviceMethod = getRegisterDeviceMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.RegisterDeviceRequest, knowledge.v1.Knowledge.RegisterDeviceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RegisterDevice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.RegisterDeviceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.RegisterDeviceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("RegisterDevice"))
              .build();
        }
      }
    }
    return getRegisterDeviceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RemoveDeviceRequest,
      knowledge.v1.Knowledge.RemoveDeviceResponse> getRemoveDeviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RemoveDevice",
      requestType = knowledge.v1.Knowledge.RemoveDeviceRequest.class,
      responseType = knowledge.v1.Knowledge.RemoveDeviceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RemoveDeviceRequest,
      knowledge.v1.Knowledge.RemoveDeviceResponse> getRemoveDeviceMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RemoveDeviceRequest, knowledge.v1.Knowledge.RemoveDeviceResponse> getRemoveDeviceMethod;
    if ((getRemoveDeviceMethod = KnowledgeServiceGrpc.getRemoveDeviceMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getRemoveDeviceMethod = KnowledgeServiceGrpc.getRemoveDeviceMethod) == null) {
          KnowledgeServiceGrpc.getRemoveDeviceMethod = getRemoveDeviceMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.RemoveDeviceRequest, knowledge.v1.Knowledge.RemoveDeviceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RemoveDevice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.RemoveDeviceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.RemoveDeviceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("RemoveDevice"))
              .build();
        }
      }
    }
    return getRemoveDeviceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetSyncStatusRequest,
      knowledge.v1.Knowledge.GetSyncStatusResponse> getGetSyncStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSyncStatus",
      requestType = knowledge.v1.Knowledge.GetSyncStatusRequest.class,
      responseType = knowledge.v1.Knowledge.GetSyncStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetSyncStatusRequest,
      knowledge.v1.Knowledge.GetSyncStatusResponse> getGetSyncStatusMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetSyncStatusRequest, knowledge.v1.Knowledge.GetSyncStatusResponse> getGetSyncStatusMethod;
    if ((getGetSyncStatusMethod = KnowledgeServiceGrpc.getGetSyncStatusMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getGetSyncStatusMethod = KnowledgeServiceGrpc.getGetSyncStatusMethod) == null) {
          KnowledgeServiceGrpc.getGetSyncStatusMethod = getGetSyncStatusMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.GetSyncStatusRequest, knowledge.v1.Knowledge.GetSyncStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSyncStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetSyncStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetSyncStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("GetSyncStatus"))
              .build();
        }
      }
    }
    return getGetSyncStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.PushRequest,
      knowledge.v1.Knowledge.PushResponse> getPushMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Push",
      requestType = knowledge.v1.Knowledge.PushRequest.class,
      responseType = knowledge.v1.Knowledge.PushResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.PushRequest,
      knowledge.v1.Knowledge.PushResponse> getPushMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.PushRequest, knowledge.v1.Knowledge.PushResponse> getPushMethod;
    if ((getPushMethod = KnowledgeServiceGrpc.getPushMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getPushMethod = KnowledgeServiceGrpc.getPushMethod) == null) {
          KnowledgeServiceGrpc.getPushMethod = getPushMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.PushRequest, knowledge.v1.Knowledge.PushResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Push"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.PushRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.PushResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("Push"))
              .build();
        }
      }
    }
    return getPushMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.PullRequest,
      knowledge.v1.Knowledge.PullResponse> getPullMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Pull",
      requestType = knowledge.v1.Knowledge.PullRequest.class,
      responseType = knowledge.v1.Knowledge.PullResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.PullRequest,
      knowledge.v1.Knowledge.PullResponse> getPullMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.PullRequest, knowledge.v1.Knowledge.PullResponse> getPullMethod;
    if ((getPullMethod = KnowledgeServiceGrpc.getPullMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getPullMethod = KnowledgeServiceGrpc.getPullMethod) == null) {
          KnowledgeServiceGrpc.getPullMethod = getPullMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.PullRequest, knowledge.v1.Knowledge.PullResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Pull"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.PullRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.PullResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("Pull"))
              .build();
        }
      }
    }
    return getPullMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SnapshotRequest,
      knowledge.v1.Knowledge.SnapshotResponse> getSnapshotMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Snapshot",
      requestType = knowledge.v1.Knowledge.SnapshotRequest.class,
      responseType = knowledge.v1.Knowledge.SnapshotResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SnapshotRequest,
      knowledge.v1.Knowledge.SnapshotResponse> getSnapshotMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SnapshotRequest, knowledge.v1.Knowledge.SnapshotResponse> getSnapshotMethod;
    if ((getSnapshotMethod = KnowledgeServiceGrpc.getSnapshotMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getSnapshotMethod = KnowledgeServiceGrpc.getSnapshotMethod) == null) {
          KnowledgeServiceGrpc.getSnapshotMethod = getSnapshotMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.SnapshotRequest, knowledge.v1.Knowledge.SnapshotResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Snapshot"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SnapshotRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SnapshotResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("Snapshot"))
              .build();
        }
      }
    }
    return getSnapshotMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.AskRequest,
      knowledge.v1.Knowledge.AskResponse> getAskMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Ask",
      requestType = knowledge.v1.Knowledge.AskRequest.class,
      responseType = knowledge.v1.Knowledge.AskResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.AskRequest,
      knowledge.v1.Knowledge.AskResponse> getAskMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.AskRequest, knowledge.v1.Knowledge.AskResponse> getAskMethod;
    if ((getAskMethod = KnowledgeServiceGrpc.getAskMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getAskMethod = KnowledgeServiceGrpc.getAskMethod) == null) {
          KnowledgeServiceGrpc.getAskMethod = getAskMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.AskRequest, knowledge.v1.Knowledge.AskResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Ask"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.AskRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.AskResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("Ask"))
              .build();
        }
      }
    }
    return getAskMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.StreamAnswerRequest,
      knowledge.v1.Knowledge.AnswerEvent> getStreamAnswerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamAnswer",
      requestType = knowledge.v1.Knowledge.StreamAnswerRequest.class,
      responseType = knowledge.v1.Knowledge.AnswerEvent.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.StreamAnswerRequest,
      knowledge.v1.Knowledge.AnswerEvent> getStreamAnswerMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.StreamAnswerRequest, knowledge.v1.Knowledge.AnswerEvent> getStreamAnswerMethod;
    if ((getStreamAnswerMethod = KnowledgeServiceGrpc.getStreamAnswerMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getStreamAnswerMethod = KnowledgeServiceGrpc.getStreamAnswerMethod) == null) {
          KnowledgeServiceGrpc.getStreamAnswerMethod = getStreamAnswerMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.StreamAnswerRequest, knowledge.v1.Knowledge.AnswerEvent>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamAnswer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.StreamAnswerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.AnswerEvent.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("StreamAnswer"))
              .build();
        }
      }
    }
    return getStreamAnswerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListConversationsRequest,
      knowledge.v1.Knowledge.ListConversationsResponse> getListConversationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListConversations",
      requestType = knowledge.v1.Knowledge.ListConversationsRequest.class,
      responseType = knowledge.v1.Knowledge.ListConversationsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListConversationsRequest,
      knowledge.v1.Knowledge.ListConversationsResponse> getListConversationsMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListConversationsRequest, knowledge.v1.Knowledge.ListConversationsResponse> getListConversationsMethod;
    if ((getListConversationsMethod = KnowledgeServiceGrpc.getListConversationsMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getListConversationsMethod = KnowledgeServiceGrpc.getListConversationsMethod) == null) {
          KnowledgeServiceGrpc.getListConversationsMethod = getListConversationsMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.ListConversationsRequest, knowledge.v1.Knowledge.ListConversationsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListConversations"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListConversationsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListConversationsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("ListConversations"))
              .build();
        }
      }
    }
    return getListConversationsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetConversationRequest,
      knowledge.v1.Knowledge.GetConversationResponse> getGetConversationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConversation",
      requestType = knowledge.v1.Knowledge.GetConversationRequest.class,
      responseType = knowledge.v1.Knowledge.GetConversationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetConversationRequest,
      knowledge.v1.Knowledge.GetConversationResponse> getGetConversationMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetConversationRequest, knowledge.v1.Knowledge.GetConversationResponse> getGetConversationMethod;
    if ((getGetConversationMethod = KnowledgeServiceGrpc.getGetConversationMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getGetConversationMethod = KnowledgeServiceGrpc.getGetConversationMethod) == null) {
          KnowledgeServiceGrpc.getGetConversationMethod = getGetConversationMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.GetConversationRequest, knowledge.v1.Knowledge.GetConversationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConversation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetConversationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetConversationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("GetConversation"))
              .build();
        }
      }
    }
    return getGetConversationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteConversationRequest,
      knowledge.v1.Knowledge.DeleteConversationResponse> getDeleteConversationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteConversation",
      requestType = knowledge.v1.Knowledge.DeleteConversationRequest.class,
      responseType = knowledge.v1.Knowledge.DeleteConversationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteConversationRequest,
      knowledge.v1.Knowledge.DeleteConversationResponse> getDeleteConversationMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteConversationRequest, knowledge.v1.Knowledge.DeleteConversationResponse> getDeleteConversationMethod;
    if ((getDeleteConversationMethod = KnowledgeServiceGrpc.getDeleteConversationMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getDeleteConversationMethod = KnowledgeServiceGrpc.getDeleteConversationMethod) == null) {
          KnowledgeServiceGrpc.getDeleteConversationMethod = getDeleteConversationMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.DeleteConversationRequest, knowledge.v1.Knowledge.DeleteConversationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteConversation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.DeleteConversationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.DeleteConversationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("DeleteConversation"))
              .build();
        }
      }
    }
    return getDeleteConversationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SummarizeRequest,
      knowledge.v1.Knowledge.SummarizeResponse> getSummarizeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Summarize",
      requestType = knowledge.v1.Knowledge.SummarizeRequest.class,
      responseType = knowledge.v1.Knowledge.SummarizeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SummarizeRequest,
      knowledge.v1.Knowledge.SummarizeResponse> getSummarizeMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SummarizeRequest, knowledge.v1.Knowledge.SummarizeResponse> getSummarizeMethod;
    if ((getSummarizeMethod = KnowledgeServiceGrpc.getSummarizeMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getSummarizeMethod = KnowledgeServiceGrpc.getSummarizeMethod) == null) {
          KnowledgeServiceGrpc.getSummarizeMethod = getSummarizeMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.SummarizeRequest, knowledge.v1.Knowledge.SummarizeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Summarize"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SummarizeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SummarizeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("Summarize"))
              .build();
        }
      }
    }
    return getSummarizeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SuggestTagsRequest,
      knowledge.v1.Knowledge.SuggestTagsResponse> getSuggestTagsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SuggestTags",
      requestType = knowledge.v1.Knowledge.SuggestTagsRequest.class,
      responseType = knowledge.v1.Knowledge.SuggestTagsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SuggestTagsRequest,
      knowledge.v1.Knowledge.SuggestTagsResponse> getSuggestTagsMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SuggestTagsRequest, knowledge.v1.Knowledge.SuggestTagsResponse> getSuggestTagsMethod;
    if ((getSuggestTagsMethod = KnowledgeServiceGrpc.getSuggestTagsMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getSuggestTagsMethod = KnowledgeServiceGrpc.getSuggestTagsMethod) == null) {
          KnowledgeServiceGrpc.getSuggestTagsMethod = getSuggestTagsMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.SuggestTagsRequest, knowledge.v1.Knowledge.SuggestTagsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SuggestTags"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SuggestTagsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SuggestTagsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("SuggestTags"))
              .build();
        }
      }
    }
    return getSuggestTagsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SemanticSearchRequest,
      knowledge.v1.Knowledge.SemanticSearchResponse> getSemanticSearchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SemanticSearch",
      requestType = knowledge.v1.Knowledge.SemanticSearchRequest.class,
      responseType = knowledge.v1.Knowledge.SemanticSearchResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SemanticSearchRequest,
      knowledge.v1.Knowledge.SemanticSearchResponse> getSemanticSearchMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SemanticSearchRequest, knowledge.v1.Knowledge.SemanticSearchResponse> getSemanticSearchMethod;
    if ((getSemanticSearchMethod = KnowledgeServiceGrpc.getSemanticSearchMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getSemanticSearchMethod = KnowledgeServiceGrpc.getSemanticSearchMethod) == null) {
          KnowledgeServiceGrpc.getSemanticSearchMethod = getSemanticSearchMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.SemanticSearchRequest, knowledge.v1.Knowledge.SemanticSearchResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SemanticSearch"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SemanticSearchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SemanticSearchResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("SemanticSearch"))
              .build();
        }
      }
    }
    return getSemanticSearchMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RelatedItemsRequest,
      knowledge.v1.Knowledge.RelatedItemsResponse> getRelatedItemsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RelatedItems",
      requestType = knowledge.v1.Knowledge.RelatedItemsRequest.class,
      responseType = knowledge.v1.Knowledge.RelatedItemsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RelatedItemsRequest,
      knowledge.v1.Knowledge.RelatedItemsResponse> getRelatedItemsMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RelatedItemsRequest, knowledge.v1.Knowledge.RelatedItemsResponse> getRelatedItemsMethod;
    if ((getRelatedItemsMethod = KnowledgeServiceGrpc.getRelatedItemsMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getRelatedItemsMethod = KnowledgeServiceGrpc.getRelatedItemsMethod) == null) {
          KnowledgeServiceGrpc.getRelatedItemsMethod = getRelatedItemsMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.RelatedItemsRequest, knowledge.v1.Knowledge.RelatedItemsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RelatedItems"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.RelatedItemsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.RelatedItemsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("RelatedItems"))
              .build();
        }
      }
    }
    return getRelatedItemsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetNoteRequest,
      knowledge.v1.Knowledge.GetNoteResponse> getGetNoteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetNote",
      requestType = knowledge.v1.Knowledge.GetNoteRequest.class,
      responseType = knowledge.v1.Knowledge.GetNoteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetNoteRequest,
      knowledge.v1.Knowledge.GetNoteResponse> getGetNoteMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetNoteRequest, knowledge.v1.Knowledge.GetNoteResponse> getGetNoteMethod;
    if ((getGetNoteMethod = KnowledgeServiceGrpc.getGetNoteMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getGetNoteMethod = KnowledgeServiceGrpc.getGetNoteMethod) == null) {
          KnowledgeServiceGrpc.getGetNoteMethod = getGetNoteMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.GetNoteRequest, knowledge.v1.Knowledge.GetNoteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetNote"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetNoteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetNoteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("GetNote"))
              .build();
        }
      }
    }
    return getGetNoteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UpdateNoteRequest,
      knowledge.v1.Knowledge.UpdateNoteResponse> getUpdateNoteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateNote",
      requestType = knowledge.v1.Knowledge.UpdateNoteRequest.class,
      responseType = knowledge.v1.Knowledge.UpdateNoteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UpdateNoteRequest,
      knowledge.v1.Knowledge.UpdateNoteResponse> getUpdateNoteMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UpdateNoteRequest, knowledge.v1.Knowledge.UpdateNoteResponse> getUpdateNoteMethod;
    if ((getUpdateNoteMethod = KnowledgeServiceGrpc.getUpdateNoteMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getUpdateNoteMethod = KnowledgeServiceGrpc.getUpdateNoteMethod) == null) {
          KnowledgeServiceGrpc.getUpdateNoteMethod = getUpdateNoteMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.UpdateNoteRequest, knowledge.v1.Knowledge.UpdateNoteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateNote"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.UpdateNoteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.UpdateNoteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("UpdateNote"))
              .build();
        }
      }
    }
    return getUpdateNoteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListRevisionsRequest,
      knowledge.v1.Knowledge.ListRevisionsResponse> getListRevisionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRevisions",
      requestType = knowledge.v1.Knowledge.ListRevisionsRequest.class,
      responseType = knowledge.v1.Knowledge.ListRevisionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListRevisionsRequest,
      knowledge.v1.Knowledge.ListRevisionsResponse> getListRevisionsMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListRevisionsRequest, knowledge.v1.Knowledge.ListRevisionsResponse> getListRevisionsMethod;
    if ((getListRevisionsMethod = KnowledgeServiceGrpc.getListRevisionsMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getListRevisionsMethod = KnowledgeServiceGrpc.getListRevisionsMethod) == null) {
          KnowledgeServiceGrpc.getListRevisionsMethod = getListRevisionsMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.ListRevisionsRequest, knowledge.v1.Knowledge.ListRevisionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRevisions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListRevisionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListRevisionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("ListRevisions"))
              .build();
        }
      }
    }
    return getListRevisionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetRevisionRequest,
      knowledge.v1.Knowledge.GetRevisionResponse> getGetRevisionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRevision",
      requestType = knowledge.v1.Knowledge.GetRevisionRequest.class,
      responseType = knowledge.v1.Knowledge.GetRevisionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetRevisionRequest,
      knowledge.v1.Knowledge.GetRevisionResponse> getGetRevisionMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetRevisionRequest, knowledge.v1.Knowledge.GetRevisionResponse> getGetRevisionMethod;
    if ((getGetRevisionMethod = KnowledgeServiceGrpc.getGetRevisionMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getGetRevisionMethod = KnowledgeServiceGrpc.getGetRevisionMethod) == null) {
          KnowledgeServiceGrpc.getGetRevisionMethod = getGetRevisionMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.GetRevisionRequest, knowledge.v1.Knowledge.GetRevisionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRevision"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetRevisionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetRevisionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("GetRevision"))
              .build();
        }
      }
    }
    return getGetRevisionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.CreateRelationRequest,
      knowledge.v1.Knowledge.CreateRelationResponse> getCreateRelationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateRelation",
      requestType = knowledge.v1.Knowledge.CreateRelationRequest.class,
      responseType = knowledge.v1.Knowledge.CreateRelationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.CreateRelationRequest,
      knowledge.v1.Knowledge.CreateRelationResponse> getCreateRelationMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.CreateRelationRequest, knowledge.v1.Knowledge.CreateRelationResponse> getCreateRelationMethod;
    if ((getCreateRelationMethod = KnowledgeServiceGrpc.getCreateRelationMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getCreateRelationMethod = KnowledgeServiceGrpc.getCreateRelationMethod) == null) {
          KnowledgeServiceGrpc.getCreateRelationMethod = getCreateRelationMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.CreateRelationRequest, knowledge.v1.Knowledge.CreateRelationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateRelation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.CreateRelationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.CreateRelationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("CreateRelation"))
              .build();
        }
      }
    }
    return getCreateRelationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteRelationRequest,
      knowledge.v1.Knowledge.DeleteRelationResponse> getDeleteRelationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteRelation",
      requestType = knowledge.v1.Knowledge.DeleteRelationRequest.class,
      responseType = knowledge.v1.Knowledge.DeleteRelationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteRelationRequest,
      knowledge.v1.Knowledge.DeleteRelationResponse> getDeleteRelationMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DeleteRelationRequest, knowledge.v1.Knowledge.DeleteRelationResponse> getDeleteRelationMethod;
    if ((getDeleteRelationMethod = KnowledgeServiceGrpc.getDeleteRelationMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getDeleteRelationMethod = KnowledgeServiceGrpc.getDeleteRelationMethod) == null) {
          KnowledgeServiceGrpc.getDeleteRelationMethod = getDeleteRelationMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.DeleteRelationRequest, knowledge.v1.Knowledge.DeleteRelationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteRelation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.DeleteRelationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.DeleteRelationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("DeleteRelation"))
              .build();
        }
      }
    }
    return getDeleteRelationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListRelationsRequest,
      knowledge.v1.Knowledge.ListRelationsResponse> getListRelationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRelations",
      requestType = knowledge.v1.Knowledge.ListRelationsRequest.class,
      responseType = knowledge.v1.Knowledge.ListRelationsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListRelationsRequest,
      knowledge.v1.Knowledge.ListRelationsResponse> getListRelationsMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListRelationsRequest, knowledge.v1.Knowledge.ListRelationsResponse> getListRelationsMethod;
    if ((getListRelationsMethod = KnowledgeServiceGrpc.getListRelationsMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getListRelationsMethod = KnowledgeServiceGrpc.getListRelationsMethod) == null) {
          KnowledgeServiceGrpc.getListRelationsMethod = getListRelationsMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.ListRelationsRequest, knowledge.v1.Knowledge.ListRelationsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRelations"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListRelationsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListRelationsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("ListRelations"))
              .build();
        }
      }
    }
    return getListRelationsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetGraphRequest,
      knowledge.v1.Knowledge.GetGraphResponse> getGetGraphMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetGraph",
      requestType = knowledge.v1.Knowledge.GetGraphRequest.class,
      responseType = knowledge.v1.Knowledge.GetGraphResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetGraphRequest,
      knowledge.v1.Knowledge.GetGraphResponse> getGetGraphMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetGraphRequest, knowledge.v1.Knowledge.GetGraphResponse> getGetGraphMethod;
    if ((getGetGraphMethod = KnowledgeServiceGrpc.getGetGraphMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getGetGraphMethod = KnowledgeServiceGrpc.getGetGraphMethod) == null) {
          KnowledgeServiceGrpc.getGetGraphMethod = getGetGraphMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.GetGraphRequest, knowledge.v1.Knowledge.GetGraphResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetGraph"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetGraphRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetGraphResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("GetGraph"))
              .build();
        }
      }
    }
    return getGetGraphMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetWorkspaceGraphRequest,
      knowledge.v1.Knowledge.GetWorkspaceGraphResponse> getGetWorkspaceGraphMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetWorkspaceGraph",
      requestType = knowledge.v1.Knowledge.GetWorkspaceGraphRequest.class,
      responseType = knowledge.v1.Knowledge.GetWorkspaceGraphResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetWorkspaceGraphRequest,
      knowledge.v1.Knowledge.GetWorkspaceGraphResponse> getGetWorkspaceGraphMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetWorkspaceGraphRequest, knowledge.v1.Knowledge.GetWorkspaceGraphResponse> getGetWorkspaceGraphMethod;
    if ((getGetWorkspaceGraphMethod = KnowledgeServiceGrpc.getGetWorkspaceGraphMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getGetWorkspaceGraphMethod = KnowledgeServiceGrpc.getGetWorkspaceGraphMethod) == null) {
          KnowledgeServiceGrpc.getGetWorkspaceGraphMethod = getGetWorkspaceGraphMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.GetWorkspaceGraphRequest, knowledge.v1.Knowledge.GetWorkspaceGraphResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetWorkspaceGraph"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetWorkspaceGraphRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetWorkspaceGraphResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("GetWorkspaceGraph"))
              .build();
        }
      }
    }
    return getGetWorkspaceGraphMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SuggestRelationsRequest,
      knowledge.v1.Knowledge.SuggestRelationsResponse> getSuggestRelationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SuggestRelations",
      requestType = knowledge.v1.Knowledge.SuggestRelationsRequest.class,
      responseType = knowledge.v1.Knowledge.SuggestRelationsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SuggestRelationsRequest,
      knowledge.v1.Knowledge.SuggestRelationsResponse> getSuggestRelationsMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SuggestRelationsRequest, knowledge.v1.Knowledge.SuggestRelationsResponse> getSuggestRelationsMethod;
    if ((getSuggestRelationsMethod = KnowledgeServiceGrpc.getSuggestRelationsMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getSuggestRelationsMethod = KnowledgeServiceGrpc.getSuggestRelationsMethod) == null) {
          KnowledgeServiceGrpc.getSuggestRelationsMethod = getSuggestRelationsMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.SuggestRelationsRequest, knowledge.v1.Knowledge.SuggestRelationsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SuggestRelations"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SuggestRelationsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SuggestRelationsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("SuggestRelations"))
              .build();
        }
      }
    }
    return getSuggestRelationsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ExportWorkspaceRequest,
      knowledge.v1.Knowledge.ExportWorkspaceResponse> getExportWorkspaceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExportWorkspace",
      requestType = knowledge.v1.Knowledge.ExportWorkspaceRequest.class,
      responseType = knowledge.v1.Knowledge.ExportWorkspaceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ExportWorkspaceRequest,
      knowledge.v1.Knowledge.ExportWorkspaceResponse> getExportWorkspaceMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ExportWorkspaceRequest, knowledge.v1.Knowledge.ExportWorkspaceResponse> getExportWorkspaceMethod;
    if ((getExportWorkspaceMethod = KnowledgeServiceGrpc.getExportWorkspaceMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getExportWorkspaceMethod = KnowledgeServiceGrpc.getExportWorkspaceMethod) == null) {
          KnowledgeServiceGrpc.getExportWorkspaceMethod = getExportWorkspaceMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.ExportWorkspaceRequest, knowledge.v1.Knowledge.ExportWorkspaceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExportWorkspace"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ExportWorkspaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ExportWorkspaceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("ExportWorkspace"))
              .build();
        }
      }
    }
    return getExportWorkspaceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ImportWorkspaceRequest,
      knowledge.v1.Knowledge.ImportWorkspaceResponse> getImportWorkspaceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportWorkspace",
      requestType = knowledge.v1.Knowledge.ImportWorkspaceRequest.class,
      responseType = knowledge.v1.Knowledge.ImportWorkspaceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ImportWorkspaceRequest,
      knowledge.v1.Knowledge.ImportWorkspaceResponse> getImportWorkspaceMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ImportWorkspaceRequest, knowledge.v1.Knowledge.ImportWorkspaceResponse> getImportWorkspaceMethod;
    if ((getImportWorkspaceMethod = KnowledgeServiceGrpc.getImportWorkspaceMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getImportWorkspaceMethod = KnowledgeServiceGrpc.getImportWorkspaceMethod) == null) {
          KnowledgeServiceGrpc.getImportWorkspaceMethod = getImportWorkspaceMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.ImportWorkspaceRequest, knowledge.v1.Knowledge.ImportWorkspaceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportWorkspace"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ImportWorkspaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ImportWorkspaceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("ImportWorkspace"))
              .build();
        }
      }
    }
    return getImportWorkspaceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListBacklinksRequest,
      knowledge.v1.Knowledge.ListBacklinksResponse> getListBacklinksMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListBacklinks",
      requestType = knowledge.v1.Knowledge.ListBacklinksRequest.class,
      responseType = knowledge.v1.Knowledge.ListBacklinksResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListBacklinksRequest,
      knowledge.v1.Knowledge.ListBacklinksResponse> getListBacklinksMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.ListBacklinksRequest, knowledge.v1.Knowledge.ListBacklinksResponse> getListBacklinksMethod;
    if ((getListBacklinksMethod = KnowledgeServiceGrpc.getListBacklinksMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getListBacklinksMethod = KnowledgeServiceGrpc.getListBacklinksMethod) == null) {
          KnowledgeServiceGrpc.getListBacklinksMethod = getListBacklinksMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.ListBacklinksRequest, knowledge.v1.Knowledge.ListBacklinksResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListBacklinks"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListBacklinksRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.ListBacklinksResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("ListBacklinks"))
              .build();
        }
      }
    }
    return getListBacklinksMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SearchItemsRequest,
      knowledge.v1.Knowledge.SearchItemsResponse> getSearchItemsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SearchItems",
      requestType = knowledge.v1.Knowledge.SearchItemsRequest.class,
      responseType = knowledge.v1.Knowledge.SearchItemsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SearchItemsRequest,
      knowledge.v1.Knowledge.SearchItemsResponse> getSearchItemsMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.SearchItemsRequest, knowledge.v1.Knowledge.SearchItemsResponse> getSearchItemsMethod;
    if ((getSearchItemsMethod = KnowledgeServiceGrpc.getSearchItemsMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getSearchItemsMethod = KnowledgeServiceGrpc.getSearchItemsMethod) == null) {
          KnowledgeServiceGrpc.getSearchItemsMethod = getSearchItemsMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.SearchItemsRequest, knowledge.v1.Knowledge.SearchItemsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SearchItems"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SearchItemsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.SearchItemsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("SearchItems"))
              .build();
        }
      }
    }
    return getSearchItemsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UploadDocumentRequest,
      knowledge.v1.Knowledge.UploadDocumentResponse> getUploadDocumentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UploadDocument",
      requestType = knowledge.v1.Knowledge.UploadDocumentRequest.class,
      responseType = knowledge.v1.Knowledge.UploadDocumentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UploadDocumentRequest,
      knowledge.v1.Knowledge.UploadDocumentResponse> getUploadDocumentMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.UploadDocumentRequest, knowledge.v1.Knowledge.UploadDocumentResponse> getUploadDocumentMethod;
    if ((getUploadDocumentMethod = KnowledgeServiceGrpc.getUploadDocumentMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getUploadDocumentMethod = KnowledgeServiceGrpc.getUploadDocumentMethod) == null) {
          KnowledgeServiceGrpc.getUploadDocumentMethod = getUploadDocumentMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.UploadDocumentRequest, knowledge.v1.Knowledge.UploadDocumentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UploadDocument"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.UploadDocumentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.UploadDocumentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("UploadDocument"))
              .build();
        }
      }
    }
    return getUploadDocumentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetDocumentRequest,
      knowledge.v1.Knowledge.GetDocumentResponse> getGetDocumentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDocument",
      requestType = knowledge.v1.Knowledge.GetDocumentRequest.class,
      responseType = knowledge.v1.Knowledge.GetDocumentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetDocumentRequest,
      knowledge.v1.Knowledge.GetDocumentResponse> getGetDocumentMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetDocumentRequest, knowledge.v1.Knowledge.GetDocumentResponse> getGetDocumentMethod;
    if ((getGetDocumentMethod = KnowledgeServiceGrpc.getGetDocumentMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getGetDocumentMethod = KnowledgeServiceGrpc.getGetDocumentMethod) == null) {
          KnowledgeServiceGrpc.getGetDocumentMethod = getGetDocumentMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.GetDocumentRequest, knowledge.v1.Knowledge.GetDocumentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDocument"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetDocumentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetDocumentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("GetDocument"))
              .build();
        }
      }
    }
    return getGetDocumentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DownloadDocumentRequest,
      knowledge.v1.Knowledge.FileChunk> getDownloadDocumentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DownloadDocument",
      requestType = knowledge.v1.Knowledge.DownloadDocumentRequest.class,
      responseType = knowledge.v1.Knowledge.FileChunk.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DownloadDocumentRequest,
      knowledge.v1.Knowledge.FileChunk> getDownloadDocumentMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.DownloadDocumentRequest, knowledge.v1.Knowledge.FileChunk> getDownloadDocumentMethod;
    if ((getDownloadDocumentMethod = KnowledgeServiceGrpc.getDownloadDocumentMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getDownloadDocumentMethod = KnowledgeServiceGrpc.getDownloadDocumentMethod) == null) {
          KnowledgeServiceGrpc.getDownloadDocumentMethod = getDownloadDocumentMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.DownloadDocumentRequest, knowledge.v1.Knowledge.FileChunk>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DownloadDocument"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.DownloadDocumentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.FileChunk.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("DownloadDocument"))
              .build();
        }
      }
    }
    return getDownloadDocumentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.AddWebPageRequest,
      knowledge.v1.Knowledge.AddWebPageResponse> getAddWebPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddWebPage",
      requestType = knowledge.v1.Knowledge.AddWebPageRequest.class,
      responseType = knowledge.v1.Knowledge.AddWebPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.AddWebPageRequest,
      knowledge.v1.Knowledge.AddWebPageResponse> getAddWebPageMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.AddWebPageRequest, knowledge.v1.Knowledge.AddWebPageResponse> getAddWebPageMethod;
    if ((getAddWebPageMethod = KnowledgeServiceGrpc.getAddWebPageMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getAddWebPageMethod = KnowledgeServiceGrpc.getAddWebPageMethod) == null) {
          KnowledgeServiceGrpc.getAddWebPageMethod = getAddWebPageMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.AddWebPageRequest, knowledge.v1.Knowledge.AddWebPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddWebPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.AddWebPageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.AddWebPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("AddWebPage"))
              .build();
        }
      }
    }
    return getAddWebPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetWebPageRequest,
      knowledge.v1.Knowledge.GetWebPageResponse> getGetWebPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetWebPage",
      requestType = knowledge.v1.Knowledge.GetWebPageRequest.class,
      responseType = knowledge.v1.Knowledge.GetWebPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetWebPageRequest,
      knowledge.v1.Knowledge.GetWebPageResponse> getGetWebPageMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetWebPageRequest, knowledge.v1.Knowledge.GetWebPageResponse> getGetWebPageMethod;
    if ((getGetWebPageMethod = KnowledgeServiceGrpc.getGetWebPageMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getGetWebPageMethod = KnowledgeServiceGrpc.getGetWebPageMethod) == null) {
          KnowledgeServiceGrpc.getGetWebPageMethod = getGetWebPageMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.GetWebPageRequest, knowledge.v1.Knowledge.GetWebPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetWebPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetWebPageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetWebPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("GetWebPage"))
              .build();
        }
      }
    }
    return getGetWebPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RefreshWebPageRequest,
      knowledge.v1.Knowledge.RefreshWebPageResponse> getRefreshWebPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RefreshWebPage",
      requestType = knowledge.v1.Knowledge.RefreshWebPageRequest.class,
      responseType = knowledge.v1.Knowledge.RefreshWebPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RefreshWebPageRequest,
      knowledge.v1.Knowledge.RefreshWebPageResponse> getRefreshWebPageMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RefreshWebPageRequest, knowledge.v1.Knowledge.RefreshWebPageResponse> getRefreshWebPageMethod;
    if ((getRefreshWebPageMethod = KnowledgeServiceGrpc.getRefreshWebPageMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getRefreshWebPageMethod = KnowledgeServiceGrpc.getRefreshWebPageMethod) == null) {
          KnowledgeServiceGrpc.getRefreshWebPageMethod = getRefreshWebPageMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.RefreshWebPageRequest, knowledge.v1.Knowledge.RefreshWebPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RefreshWebPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.RefreshWebPageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.RefreshWebPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("RefreshWebPage"))
              .build();
        }
      }
    }
    return getRefreshWebPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.AddBookRequest,
      knowledge.v1.Knowledge.AddBookResponse> getAddBookMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddBook",
      requestType = knowledge.v1.Knowledge.AddBookRequest.class,
      responseType = knowledge.v1.Knowledge.AddBookResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.AddBookRequest,
      knowledge.v1.Knowledge.AddBookResponse> getAddBookMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.AddBookRequest, knowledge.v1.Knowledge.AddBookResponse> getAddBookMethod;
    if ((getAddBookMethod = KnowledgeServiceGrpc.getAddBookMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getAddBookMethod = KnowledgeServiceGrpc.getAddBookMethod) == null) {
          KnowledgeServiceGrpc.getAddBookMethod = getAddBookMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.AddBookRequest, knowledge.v1.Knowledge.AddBookResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddBook"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.AddBookRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.AddBookResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("AddBook"))
              .build();
        }
      }
    }
    return getAddBookMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetBookRequest,
      knowledge.v1.Knowledge.GetBookResponse> getGetBookMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetBook",
      requestType = knowledge.v1.Knowledge.GetBookRequest.class,
      responseType = knowledge.v1.Knowledge.GetBookResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetBookRequest,
      knowledge.v1.Knowledge.GetBookResponse> getGetBookMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.GetBookRequest, knowledge.v1.Knowledge.GetBookResponse> getGetBookMethod;
    if ((getGetBookMethod = KnowledgeServiceGrpc.getGetBookMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getGetBookMethod = KnowledgeServiceGrpc.getGetBookMethod) == null) {
          KnowledgeServiceGrpc.getGetBookMethod = getGetBookMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.GetBookRequest, knowledge.v1.Knowledge.GetBookResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetBook"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetBookRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.GetBookResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("GetBook"))
              .build();
        }
      }
    }
    return getGetBookMethod;
  }

  private static volatile io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RefreshBookRequest,
      knowledge.v1.Knowledge.RefreshBookResponse> getRefreshBookMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RefreshBook",
      requestType = knowledge.v1.Knowledge.RefreshBookRequest.class,
      responseType = knowledge.v1.Knowledge.RefreshBookResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RefreshBookRequest,
      knowledge.v1.Knowledge.RefreshBookResponse> getRefreshBookMethod() {
    io.grpc.MethodDescriptor<knowledge.v1.Knowledge.RefreshBookRequest, knowledge.v1.Knowledge.RefreshBookResponse> getRefreshBookMethod;
    if ((getRefreshBookMethod = KnowledgeServiceGrpc.getRefreshBookMethod) == null) {
      synchronized (KnowledgeServiceGrpc.class) {
        if ((getRefreshBookMethod = KnowledgeServiceGrpc.getRefreshBookMethod) == null) {
          KnowledgeServiceGrpc.getRefreshBookMethod = getRefreshBookMethod =
              io.grpc.MethodDescriptor.<knowledge.v1.Knowledge.RefreshBookRequest, knowledge.v1.Knowledge.RefreshBookResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RefreshBook"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.RefreshBookRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  knowledge.v1.Knowledge.RefreshBookResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KnowledgeServiceMethodDescriptorSupplier("RefreshBook"))
              .build();
        }
      }
    }
    return getRefreshBookMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static KnowledgeServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KnowledgeServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KnowledgeServiceStub>() {
        @java.lang.Override
        public KnowledgeServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KnowledgeServiceStub(channel, callOptions);
        }
      };
    return KnowledgeServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static KnowledgeServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KnowledgeServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KnowledgeServiceBlockingStub>() {
        @java.lang.Override
        public KnowledgeServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KnowledgeServiceBlockingStub(channel, callOptions);
        }
      };
    return KnowledgeServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static KnowledgeServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KnowledgeServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KnowledgeServiceFutureStub>() {
        @java.lang.Override
        public KnowledgeServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KnowledgeServiceFutureStub(channel, callOptions);
        }
      };
    return KnowledgeServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * KnowledgeService is the personal knowledge base: notes, documents, web pages and books (a reference to a book of the
   * library service) in one library, with tags and collections. Everything belongs to a workspace (the personal one or a
   * family); every request names a workspace_id and the service checks the membership with the workspace service: a
   * caller who is not a member gets NOT_FOUND, as if the workspace did not exist. A workspace member may read and write
   * every item of the workspace (there is no viewer role yet).
   * Safety contract of the writes: the Create calls carry the id (a UUID made by the client) and are idempotent on it;
   * UpdateItem carries a required expected_version (ABORTED with reason VERSION_CONFLICT when stale). Errors carry a stable
   * `reason` (see reasons.json).
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * ListItems lists the items of a workspace, a page at a time, newest change first. Filters combine with AND. Permission: knowledge:item:read.
     * </pre>
     */
    default void listItems(knowledge.v1.Knowledge.ListItemsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListItemsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListItemsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetItem returns one item, also one in the trash. Permission: knowledge:item:read.
     * </pre>
     */
    default void getItem(knowledge.v1.Knowledge.GetItemRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetItemResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetItemMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateItem adds an item; a second call with the same id returns the stored item. Permission: knowledge:item:write.
     * </pre>
     */
    default void createItem(knowledge.v1.Knowledge.CreateItemRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.CreateItemResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateItemMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateItem changes the title, the status or the tags of an item; a stale expected_version is ABORTED. Permission: knowledge:item:write.
     * </pre>
     */
    default void updateItem(knowledge.v1.Knowledge.UpdateItemRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UpdateItemResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateItemMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteItem moves an item to the trash (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    default void deleteItem(knowledge.v1.Knowledge.DeleteItemRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteItemResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteItemMethod(), responseObserver);
    }

    /**
     * <pre>
     * RestoreItem takes an item out of the trash (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    default void restoreItem(knowledge.v1.Knowledge.RestoreItemRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RestoreItemResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRestoreItemMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListTags lists the tags of a workspace with the number of live items. Permission: knowledge:item:read.
     * </pre>
     */
    default void listTags(knowledge.v1.Knowledge.ListTagsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListTagsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListTagsMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateTag adds a tag; idempotent on the id, and on the name (case insensitive: the existing tag is returned). Permission: knowledge:item:write.
     * </pre>
     */
    default void createTag(knowledge.v1.Knowledge.CreateTagRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.CreateTagResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTagMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateTag renames a tag or changes its color. Permission: knowledge:item:write.
     * </pre>
     */
    default void updateTag(knowledge.v1.Knowledge.UpdateTagRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UpdateTagResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTagMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteTag deletes a tag and removes it from its items (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    default void deleteTag(knowledge.v1.Knowledge.DeleteTagRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteTagResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteTagMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListCollections lists the collections of a workspace as a flat list ordered by parent and position. Permission: knowledge:item:read.
     * </pre>
     */
    default void listCollections(knowledge.v1.Knowledge.ListCollectionsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListCollectionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListCollectionsMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateCollection adds a collection (optionally under a parent); idempotent on the id. Permission: knowledge:item:write.
     * </pre>
     */
    default void createCollection(knowledge.v1.Knowledge.CreateCollectionRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.CreateCollectionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateCollectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateCollection renames, moves or reorders a collection; a move below itself is INVALID_ARGUMENT. Permission: knowledge:item:write.
     * </pre>
     */
    default void updateCollection(knowledge.v1.Knowledge.UpdateCollectionRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UpdateCollectionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateCollectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteCollection deletes a collection; its children move up one level and its items stay (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    default void deleteCollection(knowledge.v1.Knowledge.DeleteCollectionRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteCollectionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteCollectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetItemCollections replaces the collections an item is in. Permission: knowledge:item:write.
     * </pre>
     */
    default void setItemCollections(knowledge.v1.Knowledge.SetItemCollectionsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SetItemCollectionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetItemCollectionsMethod(), responseObserver);
    }

    /**
     * <pre>
     * RegisterDevice records a browser or app of the caller for sync (a person has at most 20; the oldest unused is replaced).
     * The caller is the only input of the access check, no workspace. Permission: knowledge:item:write.
     * </pre>
     */
    default void registerDevice(knowledge.v1.Knowledge.RegisterDeviceRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RegisterDeviceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRegisterDeviceMethod(), responseObserver);
    }

    /**
     * <pre>
     * RemoveDevice forgets a device of the caller. Permission: knowledge:item:write.
     * </pre>
     */
    default void removeDevice(knowledge.v1.Knowledge.RemoveDeviceRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RemoveDeviceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRemoveDeviceMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetSyncStatus tells the position of the change log of a workspace and the devices of the caller. Permission: knowledge:item:read.
     * </pre>
     */
    default void getSyncStatus(knowledge.v1.Knowledge.GetSyncStatusRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetSyncStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSyncStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * Push applies the operations a device made offline, in order. Every operation has an id; one that was applied before
     * answers with the stored result, so a retry is safe. Each result is OK, CONFLICT (stale base_version, with the
     * server_version) or REJECTED (with a reason). Permission: knowledge:item:write.
     * </pre>
     */
    default void push(knowledge.v1.Knowledge.PushRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.PushResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPushMethod(), responseObserver);
    }

    /**
     * <pre>
     * Pull returns what changed in a workspace after a cursor (the latest state of each entity changed, or its removal).
     * reset is true when the cursor is older than the log kept: read Snapshot instead. Permission: knowledge:item:read.
     * </pre>
     */
    default void pull(knowledge.v1.Knowledge.PullRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.PullResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPullMethod(), responseObserver);
    }

    /**
     * <pre>
     * Snapshot returns the whole workspace a page at a time (items with note bodies, then tags and collections) with the
     * cursor to Pull from afterwards. Permission: knowledge:item:read.
     * </pre>
     */
    default void snapshot(knowledge.v1.Knowledge.SnapshotRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SnapshotResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSnapshotMethod(), responseObserver);
    }

    /**
     * <pre>
     * Ask puts a question to the assistant: it finds the passages of the workspace (or of the items named) that answer it, stores
     * the question with those sources and returns the answer message as `pending` (with its sources); the text is written by
     * StreamAnswer. When nothing in the knowledge base is near the question the answer is `no_sources` at once and no model is
     * called. Idempotent on message_id. Permission: knowledge:ai:use.
     * </pre>
     */
    default void ask(knowledge.v1.Knowledge.AskRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.AskResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAskMethod(), responseObserver);
    }

    /**
     * <pre>
     * StreamAnswer writes the answer of a pending (or failed) message and streams it as server-sent events: `delta` events with
     * the text, then one `done` event with the whole message. Reading a finished message answers with `done` at once. Permission: knowledge:ai:use.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * </pre>
     */
    default void streamAnswer(knowledge.v1.Knowledge.StreamAnswerRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.AnswerEvent> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamAnswerMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListConversations lists the caller's own conversations of the workspace, the latest first. Permission: knowledge:ai:use.
     * </pre>
     */
    default void listConversations(knowledge.v1.Knowledge.ListConversationsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListConversationsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListConversationsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetConversation returns one of the caller's conversations with its messages and their sources. Permission: knowledge:ai:use.
     * </pre>
     */
    default void getConversation(knowledge.v1.Knowledge.GetConversationRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetConversationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConversationMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteConversation removes one of the caller's conversations. Permission: knowledge:ai:use.
     * </pre>
     */
    default void deleteConversation(knowledge.v1.Knowledge.DeleteConversationRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteConversationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteConversationMethod(), responseObserver);
    }

    /**
     * <pre>
     * Summarize writes a short summary of one item with the model. Permission: knowledge:ai:use.
     * </pre>
     */
    default void summarize(knowledge.v1.Knowledge.SummarizeRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SummarizeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSummarizeMethod(), responseObserver);
    }

    /**
     * <pre>
     * SuggestTags proposes tags for an item (existing ones where they fit); nothing is changed until the caller applies them. Permission: knowledge:ai:use.
     * </pre>
     */
    default void suggestTags(knowledge.v1.Knowledge.SuggestTagsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SuggestTagsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSuggestTagsMethod(), responseObserver);
    }

    /**
     * <pre>
     * SemanticSearch finds the passages nearest to a query by meaning and by words, best item first (one passage per item).
     * The query is sent to the embedding provider. Permission: knowledge:ai:use.
     * </pre>
     */
    default void semanticSearch(knowledge.v1.Knowledge.SemanticSearchRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SemanticSearchResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSemanticSearchMethod(), responseObserver);
    }

    /**
     * <pre>
     * RelatedItems lists the items whose passages are nearest to the ones of an item (no model is called). Permission: knowledge:item:read.
     * </pre>
     */
    default void relatedItems(knowledge.v1.Knowledge.RelatedItemsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RelatedItemsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRelatedItemsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetNote returns the body of a note with its item. Permission: knowledge:item:read.
     * </pre>
     */
    default void getNote(knowledge.v1.Knowledge.GetNoteRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetNoteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetNoteMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateNote saves the title and the body of a note; a stale expected_version is ABORTED with reason version_conflict and the server_version. A change of the body keeps a revision. Permission: knowledge:item:write.
     * </pre>
     */
    default void updateNote(knowledge.v1.Knowledge.UpdateNoteRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UpdateNoteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateNoteMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListRevisions lists the revisions of a note, newest first, without their bodies. Permission: knowledge:item:read.
     * </pre>
     */
    default void listRevisions(knowledge.v1.Knowledge.ListRevisionsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListRevisionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRevisionsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetRevision returns one revision of a note with its body. Permission: knowledge:item:read.
     * </pre>
     */
    default void getRevision(knowledge.v1.Knowledge.GetRevisionRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetRevisionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRevisionMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateRelation links two live items of the workspace by a person (origin user). The same link again changes nothing; it
     * replaces an AI suggestion for the pair. Permission: knowledge:item:write.
     * </pre>
     */
    default void createRelation(knowledge.v1.Knowledge.CreateRelationRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.CreateRelationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateRelationMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteRelation removes a link made by a person or suggested by the AI (idempotent). A link that comes from the text of a
     * note (origin content) is changed in the note: FAILED_PRECONDITION. Permission: knowledge:item:write.
     * </pre>
     */
    default void deleteRelation(knowledge.v1.Knowledge.DeleteRelationRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteRelationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteRelationMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListRelations lists the links of an item in both directions, with the item at the other end (live items only).
     * Permission: knowledge:item:read.
     * </pre>
     */
    default void listRelations(knowledge.v1.Knowledge.ListRelationsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListRelationsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRelationsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetGraph returns the neighbourhood of an item, up to depth 2 and at most 150 items: the items and the links between them.
     * Filters apply to the items other than the centre. Permission: knowledge:item:read.
     * </pre>
     */
    default void getGraph(knowledge.v1.Knowledge.GetGraphRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetGraphResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetGraphMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetWorkspaceGraph returns the whole graph of a workspace: its live items, the best linked first, and the links between
     * them, at most 1500 items and 6000 links. Permission: knowledge:item:read.
     * </pre>
     */
    default void getWorkspaceGraph(knowledge.v1.Knowledge.GetWorkspaceGraphRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetWorkspaceGraphResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetWorkspaceGraphMethod(), responseObserver);
    }

    /**
     * <pre>
     * SuggestRelations replaces the AI suggestions of an item (origin ai, kind related_to) by the items whose passages are
     * nearest, leaving every link of a person alone. Permission: knowledge:ai:use.
     * </pre>
     */
    default void suggestRelations(knowledge.v1.Knowledge.SuggestRelationsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SuggestRelationsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSuggestRelationsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ExportWorkspace streams a zip of everything live in the workspace: manifest.json (items, tags, collections, the links a person
     * made), the notes as the editor's JSON and as Markdown, the original files of documents and the saved web pages. Books are
     * references: their files stay in the library. The first chunk has the file name. Permission: knowledge:item:read.
     * </pre>
     */
    default void exportWorkspace(knowledge.v1.Knowledge.ExportWorkspaceRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ExportWorkspaceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExportWorkspaceMethod(), responseObserver);
    }

    /**
     * <pre>
     * ImportWorkspace reads a zip made by ExportWorkspace and adds its content to the workspace under new ids (an import twice
     * adds twice). Tags and collections of the same name are reused. Web pages are fetched again; books are added when they are in
     * the caller's library. Permission: knowledge:item:write.
     * </pre>
     */
    default io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ImportWorkspaceRequest> importWorkspace(
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ImportWorkspaceResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getImportWorkspaceMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListBacklinks lists the live items that link to an item. Permission: knowledge:item:read.
     * </pre>
     */
    default void listBacklinks(knowledge.v1.Knowledge.ListBacklinksRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListBacklinksResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListBacklinksMethod(), responseObserver);
    }

    /**
     * <pre>
     * SearchItems searches the titles and the text of the items of a workspace, best match first, with the matching passage. Permission: knowledge:item:read.
     * </pre>
     */
    default void searchItems(knowledge.v1.Knowledge.SearchItemsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SearchItemsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchItemsMethod(), responseObserver);
    }

    /**
     * <pre>
     * UploadDocument receives the file of a document item (the first message names the workspace, the item id, the file name and
     * the title; every message may carry a part of the file in `data`). The service checks the size, the signature of the file
     * (never the content type the client claims) and keeps the SHA-256, stores the file and queues the text extraction. It is
     * idempotent on the id: the same id with the same bytes returns the stored document. Permission: knowledge:item:write.
     * buf:lint:ignore RPC_REQUEST_STANDARD_NAME
     * </pre>
     */
    default io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UploadDocumentRequest> uploadDocument(
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UploadDocumentResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getUploadDocumentMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetDocument returns the file facts of a document item and how far its text extraction is. Permission: knowledge:item:read.
     * </pre>
     */
    default void getDocument(knowledge.v1.Knowledge.GetDocumentRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetDocumentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDocumentMethod(), responseObserver);
    }

    /**
     * <pre>
     * DownloadDocument streams the file (the first chunk has filename, size and content_type). Permission: knowledge:item:read.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    default void downloadDocument(knowledge.v1.Knowledge.DownloadDocumentRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.FileChunk> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDownloadDocumentMethod(), responseObserver);
    }

    /**
     * <pre>
     * AddWebPage saves a web address as an item of type web and queues the fetch (the worker downloads the page, keeps a safe
     * copy of its main content and its text). Only http(s) addresses of the public internet work. Idempotent on the id: the
     * same id with the same address returns the stored page. Permission: knowledge:item:write.
     * </pre>
     */
    default void addWebPage(knowledge.v1.Knowledge.AddWebPageRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.AddWebPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddWebPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetWebPage returns a web item with the safe copy of the page and how far the fetch is. Permission: knowledge:item:read.
     * </pre>
     */
    default void getWebPage(knowledge.v1.Knowledge.GetWebPageRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetWebPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetWebPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * RefreshWebPage queues a new fetch of the address; the old copy stays until the new one arrives. Permission: knowledge:item:write.
     * </pre>
     */
    default void refreshWebPage(knowledge.v1.Knowledge.RefreshWebPageRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RefreshWebPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRefreshWebPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * AddBook puts a book of the caller's library (library service) in the knowledge base as an item of type book and queues the
     * reading of its text. Only books the caller owns can be added; a book is in a workspace once. The file stays in the library;
     * reading, highlights and progress stay in the reader. Idempotent on the id. Permission: knowledge:item:write.
     * </pre>
     */
    default void addBook(knowledge.v1.Knowledge.AddBookRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.AddBookResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddBookMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetBook returns a book item with the state of the reading of its text. Permission: knowledge:item:read.
     * </pre>
     */
    default void getBook(knowledge.v1.Knowledge.GetBookRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetBookResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetBookMethod(), responseObserver);
    }

    /**
     * <pre>
     * RefreshBook queues a new reading of the text of the book. Permission: knowledge:item:write.
     * </pre>
     */
    default void refreshBook(knowledge.v1.Knowledge.RefreshBookRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RefreshBookResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRefreshBookMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service KnowledgeService.
   * <pre>
   * KnowledgeService is the personal knowledge base: notes, documents, web pages and books (a reference to a book of the
   * library service) in one library, with tags and collections. Everything belongs to a workspace (the personal one or a
   * family); every request names a workspace_id and the service checks the membership with the workspace service: a
   * caller who is not a member gets NOT_FOUND, as if the workspace did not exist. A workspace member may read and write
   * every item of the workspace (there is no viewer role yet).
   * Safety contract of the writes: the Create calls carry the id (a UUID made by the client) and are idempotent on it;
   * UpdateItem carries a required expected_version (ABORTED with reason VERSION_CONFLICT when stale). Errors carry a stable
   * `reason` (see reasons.json).
   * </pre>
   */
  public static abstract class KnowledgeServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return KnowledgeServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service KnowledgeService.
   * <pre>
   * KnowledgeService is the personal knowledge base: notes, documents, web pages and books (a reference to a book of the
   * library service) in one library, with tags and collections. Everything belongs to a workspace (the personal one or a
   * family); every request names a workspace_id and the service checks the membership with the workspace service: a
   * caller who is not a member gets NOT_FOUND, as if the workspace did not exist. A workspace member may read and write
   * every item of the workspace (there is no viewer role yet).
   * Safety contract of the writes: the Create calls carry the id (a UUID made by the client) and are idempotent on it;
   * UpdateItem carries a required expected_version (ABORTED with reason VERSION_CONFLICT when stale). Errors carry a stable
   * `reason` (see reasons.json).
   * </pre>
   */
  public static final class KnowledgeServiceStub
      extends io.grpc.stub.AbstractAsyncStub<KnowledgeServiceStub> {
    private KnowledgeServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KnowledgeServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KnowledgeServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListItems lists the items of a workspace, a page at a time, newest change first. Filters combine with AND. Permission: knowledge:item:read.
     * </pre>
     */
    public void listItems(knowledge.v1.Knowledge.ListItemsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListItemsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListItemsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetItem returns one item, also one in the trash. Permission: knowledge:item:read.
     * </pre>
     */
    public void getItem(knowledge.v1.Knowledge.GetItemRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetItemResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetItemMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateItem adds an item; a second call with the same id returns the stored item. Permission: knowledge:item:write.
     * </pre>
     */
    public void createItem(knowledge.v1.Knowledge.CreateItemRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.CreateItemResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateItemMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateItem changes the title, the status or the tags of an item; a stale expected_version is ABORTED. Permission: knowledge:item:write.
     * </pre>
     */
    public void updateItem(knowledge.v1.Knowledge.UpdateItemRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UpdateItemResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateItemMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteItem moves an item to the trash (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    public void deleteItem(knowledge.v1.Knowledge.DeleteItemRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteItemResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteItemMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RestoreItem takes an item out of the trash (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    public void restoreItem(knowledge.v1.Knowledge.RestoreItemRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RestoreItemResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRestoreItemMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListTags lists the tags of a workspace with the number of live items. Permission: knowledge:item:read.
     * </pre>
     */
    public void listTags(knowledge.v1.Knowledge.ListTagsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListTagsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListTagsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateTag adds a tag; idempotent on the id, and on the name (case insensitive: the existing tag is returned). Permission: knowledge:item:write.
     * </pre>
     */
    public void createTag(knowledge.v1.Knowledge.CreateTagRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.CreateTagResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTagMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateTag renames a tag or changes its color. Permission: knowledge:item:write.
     * </pre>
     */
    public void updateTag(knowledge.v1.Knowledge.UpdateTagRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UpdateTagResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTagMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteTag deletes a tag and removes it from its items (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    public void deleteTag(knowledge.v1.Knowledge.DeleteTagRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteTagResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteTagMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListCollections lists the collections of a workspace as a flat list ordered by parent and position. Permission: knowledge:item:read.
     * </pre>
     */
    public void listCollections(knowledge.v1.Knowledge.ListCollectionsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListCollectionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListCollectionsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateCollection adds a collection (optionally under a parent); idempotent on the id. Permission: knowledge:item:write.
     * </pre>
     */
    public void createCollection(knowledge.v1.Knowledge.CreateCollectionRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.CreateCollectionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateCollectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateCollection renames, moves or reorders a collection; a move below itself is INVALID_ARGUMENT. Permission: knowledge:item:write.
     * </pre>
     */
    public void updateCollection(knowledge.v1.Knowledge.UpdateCollectionRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UpdateCollectionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateCollectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteCollection deletes a collection; its children move up one level and its items stay (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    public void deleteCollection(knowledge.v1.Knowledge.DeleteCollectionRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteCollectionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteCollectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetItemCollections replaces the collections an item is in. Permission: knowledge:item:write.
     * </pre>
     */
    public void setItemCollections(knowledge.v1.Knowledge.SetItemCollectionsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SetItemCollectionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetItemCollectionsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RegisterDevice records a browser or app of the caller for sync (a person has at most 20; the oldest unused is replaced).
     * The caller is the only input of the access check, no workspace. Permission: knowledge:item:write.
     * </pre>
     */
    public void registerDevice(knowledge.v1.Knowledge.RegisterDeviceRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RegisterDeviceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRegisterDeviceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RemoveDevice forgets a device of the caller. Permission: knowledge:item:write.
     * </pre>
     */
    public void removeDevice(knowledge.v1.Knowledge.RemoveDeviceRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RemoveDeviceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRemoveDeviceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetSyncStatus tells the position of the change log of a workspace and the devices of the caller. Permission: knowledge:item:read.
     * </pre>
     */
    public void getSyncStatus(knowledge.v1.Knowledge.GetSyncStatusRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetSyncStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSyncStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Push applies the operations a device made offline, in order. Every operation has an id; one that was applied before
     * answers with the stored result, so a retry is safe. Each result is OK, CONFLICT (stale base_version, with the
     * server_version) or REJECTED (with a reason). Permission: knowledge:item:write.
     * </pre>
     */
    public void push(knowledge.v1.Knowledge.PushRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.PushResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPushMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Pull returns what changed in a workspace after a cursor (the latest state of each entity changed, or its removal).
     * reset is true when the cursor is older than the log kept: read Snapshot instead. Permission: knowledge:item:read.
     * </pre>
     */
    public void pull(knowledge.v1.Knowledge.PullRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.PullResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPullMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Snapshot returns the whole workspace a page at a time (items with note bodies, then tags and collections) with the
     * cursor to Pull from afterwards. Permission: knowledge:item:read.
     * </pre>
     */
    public void snapshot(knowledge.v1.Knowledge.SnapshotRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SnapshotResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSnapshotMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Ask puts a question to the assistant: it finds the passages of the workspace (or of the items named) that answer it, stores
     * the question with those sources and returns the answer message as `pending` (with its sources); the text is written by
     * StreamAnswer. When nothing in the knowledge base is near the question the answer is `no_sources` at once and no model is
     * called. Idempotent on message_id. Permission: knowledge:ai:use.
     * </pre>
     */
    public void ask(knowledge.v1.Knowledge.AskRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.AskResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAskMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * StreamAnswer writes the answer of a pending (or failed) message and streams it as server-sent events: `delta` events with
     * the text, then one `done` event with the whole message. Reading a finished message answers with `done` at once. Permission: knowledge:ai:use.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * </pre>
     */
    public void streamAnswer(knowledge.v1.Knowledge.StreamAnswerRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.AnswerEvent> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamAnswerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListConversations lists the caller's own conversations of the workspace, the latest first. Permission: knowledge:ai:use.
     * </pre>
     */
    public void listConversations(knowledge.v1.Knowledge.ListConversationsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListConversationsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListConversationsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetConversation returns one of the caller's conversations with its messages and their sources. Permission: knowledge:ai:use.
     * </pre>
     */
    public void getConversation(knowledge.v1.Knowledge.GetConversationRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetConversationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConversationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteConversation removes one of the caller's conversations. Permission: knowledge:ai:use.
     * </pre>
     */
    public void deleteConversation(knowledge.v1.Knowledge.DeleteConversationRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteConversationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteConversationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Summarize writes a short summary of one item with the model. Permission: knowledge:ai:use.
     * </pre>
     */
    public void summarize(knowledge.v1.Knowledge.SummarizeRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SummarizeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSummarizeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SuggestTags proposes tags for an item (existing ones where they fit); nothing is changed until the caller applies them. Permission: knowledge:ai:use.
     * </pre>
     */
    public void suggestTags(knowledge.v1.Knowledge.SuggestTagsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SuggestTagsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSuggestTagsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SemanticSearch finds the passages nearest to a query by meaning and by words, best item first (one passage per item).
     * The query is sent to the embedding provider. Permission: knowledge:ai:use.
     * </pre>
     */
    public void semanticSearch(knowledge.v1.Knowledge.SemanticSearchRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SemanticSearchResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSemanticSearchMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RelatedItems lists the items whose passages are nearest to the ones of an item (no model is called). Permission: knowledge:item:read.
     * </pre>
     */
    public void relatedItems(knowledge.v1.Knowledge.RelatedItemsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RelatedItemsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRelatedItemsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetNote returns the body of a note with its item. Permission: knowledge:item:read.
     * </pre>
     */
    public void getNote(knowledge.v1.Knowledge.GetNoteRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetNoteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetNoteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateNote saves the title and the body of a note; a stale expected_version is ABORTED with reason version_conflict and the server_version. A change of the body keeps a revision. Permission: knowledge:item:write.
     * </pre>
     */
    public void updateNote(knowledge.v1.Knowledge.UpdateNoteRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UpdateNoteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateNoteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListRevisions lists the revisions of a note, newest first, without their bodies. Permission: knowledge:item:read.
     * </pre>
     */
    public void listRevisions(knowledge.v1.Knowledge.ListRevisionsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListRevisionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRevisionsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetRevision returns one revision of a note with its body. Permission: knowledge:item:read.
     * </pre>
     */
    public void getRevision(knowledge.v1.Knowledge.GetRevisionRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetRevisionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRevisionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateRelation links two live items of the workspace by a person (origin user). The same link again changes nothing; it
     * replaces an AI suggestion for the pair. Permission: knowledge:item:write.
     * </pre>
     */
    public void createRelation(knowledge.v1.Knowledge.CreateRelationRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.CreateRelationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateRelationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteRelation removes a link made by a person or suggested by the AI (idempotent). A link that comes from the text of a
     * note (origin content) is changed in the note: FAILED_PRECONDITION. Permission: knowledge:item:write.
     * </pre>
     */
    public void deleteRelation(knowledge.v1.Knowledge.DeleteRelationRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteRelationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteRelationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListRelations lists the links of an item in both directions, with the item at the other end (live items only).
     * Permission: knowledge:item:read.
     * </pre>
     */
    public void listRelations(knowledge.v1.Knowledge.ListRelationsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListRelationsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRelationsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetGraph returns the neighbourhood of an item, up to depth 2 and at most 150 items: the items and the links between them.
     * Filters apply to the items other than the centre. Permission: knowledge:item:read.
     * </pre>
     */
    public void getGraph(knowledge.v1.Knowledge.GetGraphRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetGraphResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetGraphMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetWorkspaceGraph returns the whole graph of a workspace: its live items, the best linked first, and the links between
     * them, at most 1500 items and 6000 links. Permission: knowledge:item:read.
     * </pre>
     */
    public void getWorkspaceGraph(knowledge.v1.Knowledge.GetWorkspaceGraphRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetWorkspaceGraphResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetWorkspaceGraphMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SuggestRelations replaces the AI suggestions of an item (origin ai, kind related_to) by the items whose passages are
     * nearest, leaving every link of a person alone. Permission: knowledge:ai:use.
     * </pre>
     */
    public void suggestRelations(knowledge.v1.Knowledge.SuggestRelationsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SuggestRelationsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSuggestRelationsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ExportWorkspace streams a zip of everything live in the workspace: manifest.json (items, tags, collections, the links a person
     * made), the notes as the editor's JSON and as Markdown, the original files of documents and the saved web pages. Books are
     * references: their files stay in the library. The first chunk has the file name. Permission: knowledge:item:read.
     * </pre>
     */
    public void exportWorkspace(knowledge.v1.Knowledge.ExportWorkspaceRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ExportWorkspaceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getExportWorkspaceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ImportWorkspace reads a zip made by ExportWorkspace and adds its content to the workspace under new ids (an import twice
     * adds twice). Tags and collections of the same name are reused. Web pages are fetched again; books are added when they are in
     * the caller's library. Permission: knowledge:item:write.
     * </pre>
     */
    public io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ImportWorkspaceRequest> importWorkspace(
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ImportWorkspaceResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getImportWorkspaceMethod(), getCallOptions()), responseObserver);
    }

    /**
     * <pre>
     * ListBacklinks lists the live items that link to an item. Permission: knowledge:item:read.
     * </pre>
     */
    public void listBacklinks(knowledge.v1.Knowledge.ListBacklinksRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListBacklinksResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListBacklinksMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SearchItems searches the titles and the text of the items of a workspace, best match first, with the matching passage. Permission: knowledge:item:read.
     * </pre>
     */
    public void searchItems(knowledge.v1.Knowledge.SearchItemsRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SearchItemsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchItemsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UploadDocument receives the file of a document item (the first message names the workspace, the item id, the file name and
     * the title; every message may carry a part of the file in `data`). The service checks the size, the signature of the file
     * (never the content type the client claims) and keeps the SHA-256, stores the file and queues the text extraction. It is
     * idempotent on the id: the same id with the same bytes returns the stored document. Permission: knowledge:item:write.
     * buf:lint:ignore RPC_REQUEST_STANDARD_NAME
     * </pre>
     */
    public io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UploadDocumentRequest> uploadDocument(
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UploadDocumentResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getUploadDocumentMethod(), getCallOptions()), responseObserver);
    }

    /**
     * <pre>
     * GetDocument returns the file facts of a document item and how far its text extraction is. Permission: knowledge:item:read.
     * </pre>
     */
    public void getDocument(knowledge.v1.Knowledge.GetDocumentRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetDocumentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDocumentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DownloadDocument streams the file (the first chunk has filename, size and content_type). Permission: knowledge:item:read.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    public void downloadDocument(knowledge.v1.Knowledge.DownloadDocumentRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.FileChunk> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getDownloadDocumentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AddWebPage saves a web address as an item of type web and queues the fetch (the worker downloads the page, keeps a safe
     * copy of its main content and its text). Only http(s) addresses of the public internet work. Idempotent on the id: the
     * same id with the same address returns the stored page. Permission: knowledge:item:write.
     * </pre>
     */
    public void addWebPage(knowledge.v1.Knowledge.AddWebPageRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.AddWebPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddWebPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetWebPage returns a web item with the safe copy of the page and how far the fetch is. Permission: knowledge:item:read.
     * </pre>
     */
    public void getWebPage(knowledge.v1.Knowledge.GetWebPageRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetWebPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetWebPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RefreshWebPage queues a new fetch of the address; the old copy stays until the new one arrives. Permission: knowledge:item:write.
     * </pre>
     */
    public void refreshWebPage(knowledge.v1.Knowledge.RefreshWebPageRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RefreshWebPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRefreshWebPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AddBook puts a book of the caller's library (library service) in the knowledge base as an item of type book and queues the
     * reading of its text. Only books the caller owns can be added; a book is in a workspace once. The file stays in the library;
     * reading, highlights and progress stay in the reader. Idempotent on the id. Permission: knowledge:item:write.
     * </pre>
     */
    public void addBook(knowledge.v1.Knowledge.AddBookRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.AddBookResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddBookMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetBook returns a book item with the state of the reading of its text. Permission: knowledge:item:read.
     * </pre>
     */
    public void getBook(knowledge.v1.Knowledge.GetBookRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetBookResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetBookMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RefreshBook queues a new reading of the text of the book. Permission: knowledge:item:write.
     * </pre>
     */
    public void refreshBook(knowledge.v1.Knowledge.RefreshBookRequest request,
        io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RefreshBookResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRefreshBookMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service KnowledgeService.
   * <pre>
   * KnowledgeService is the personal knowledge base: notes, documents, web pages and books (a reference to a book of the
   * library service) in one library, with tags and collections. Everything belongs to a workspace (the personal one or a
   * family); every request names a workspace_id and the service checks the membership with the workspace service: a
   * caller who is not a member gets NOT_FOUND, as if the workspace did not exist. A workspace member may read and write
   * every item of the workspace (there is no viewer role yet).
   * Safety contract of the writes: the Create calls carry the id (a UUID made by the client) and are idempotent on it;
   * UpdateItem carries a required expected_version (ABORTED with reason VERSION_CONFLICT when stale). Errors carry a stable
   * `reason` (see reasons.json).
   * </pre>
   */
  public static final class KnowledgeServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<KnowledgeServiceBlockingStub> {
    private KnowledgeServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KnowledgeServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KnowledgeServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListItems lists the items of a workspace, a page at a time, newest change first. Filters combine with AND. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.ListItemsResponse listItems(knowledge.v1.Knowledge.ListItemsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListItemsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetItem returns one item, also one in the trash. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.GetItemResponse getItem(knowledge.v1.Knowledge.GetItemRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetItemMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateItem adds an item; a second call with the same id returns the stored item. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.CreateItemResponse createItem(knowledge.v1.Knowledge.CreateItemRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateItemMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateItem changes the title, the status or the tags of an item; a stale expected_version is ABORTED. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.UpdateItemResponse updateItem(knowledge.v1.Knowledge.UpdateItemRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateItemMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteItem moves an item to the trash (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.DeleteItemResponse deleteItem(knowledge.v1.Knowledge.DeleteItemRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteItemMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RestoreItem takes an item out of the trash (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.RestoreItemResponse restoreItem(knowledge.v1.Knowledge.RestoreItemRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRestoreItemMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListTags lists the tags of a workspace with the number of live items. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.ListTagsResponse listTags(knowledge.v1.Knowledge.ListTagsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListTagsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateTag adds a tag; idempotent on the id, and on the name (case insensitive: the existing tag is returned). Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.CreateTagResponse createTag(knowledge.v1.Knowledge.CreateTagRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTagMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateTag renames a tag or changes its color. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.UpdateTagResponse updateTag(knowledge.v1.Knowledge.UpdateTagRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTagMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteTag deletes a tag and removes it from its items (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.DeleteTagResponse deleteTag(knowledge.v1.Knowledge.DeleteTagRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteTagMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListCollections lists the collections of a workspace as a flat list ordered by parent and position. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.ListCollectionsResponse listCollections(knowledge.v1.Knowledge.ListCollectionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListCollectionsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateCollection adds a collection (optionally under a parent); idempotent on the id. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.CreateCollectionResponse createCollection(knowledge.v1.Knowledge.CreateCollectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateCollectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateCollection renames, moves or reorders a collection; a move below itself is INVALID_ARGUMENT. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.UpdateCollectionResponse updateCollection(knowledge.v1.Knowledge.UpdateCollectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateCollectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteCollection deletes a collection; its children move up one level and its items stay (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.DeleteCollectionResponse deleteCollection(knowledge.v1.Knowledge.DeleteCollectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteCollectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetItemCollections replaces the collections an item is in. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.SetItemCollectionsResponse setItemCollections(knowledge.v1.Knowledge.SetItemCollectionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetItemCollectionsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RegisterDevice records a browser or app of the caller for sync (a person has at most 20; the oldest unused is replaced).
     * The caller is the only input of the access check, no workspace. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.RegisterDeviceResponse registerDevice(knowledge.v1.Knowledge.RegisterDeviceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRegisterDeviceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RemoveDevice forgets a device of the caller. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.RemoveDeviceResponse removeDevice(knowledge.v1.Knowledge.RemoveDeviceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRemoveDeviceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetSyncStatus tells the position of the change log of a workspace and the devices of the caller. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.GetSyncStatusResponse getSyncStatus(knowledge.v1.Knowledge.GetSyncStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSyncStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Push applies the operations a device made offline, in order. Every operation has an id; one that was applied before
     * answers with the stored result, so a retry is safe. Each result is OK, CONFLICT (stale base_version, with the
     * server_version) or REJECTED (with a reason). Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.PushResponse push(knowledge.v1.Knowledge.PushRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPushMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Pull returns what changed in a workspace after a cursor (the latest state of each entity changed, or its removal).
     * reset is true when the cursor is older than the log kept: read Snapshot instead. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.PullResponse pull(knowledge.v1.Knowledge.PullRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPullMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Snapshot returns the whole workspace a page at a time (items with note bodies, then tags and collections) with the
     * cursor to Pull from afterwards. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.SnapshotResponse snapshot(knowledge.v1.Knowledge.SnapshotRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSnapshotMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Ask puts a question to the assistant: it finds the passages of the workspace (or of the items named) that answer it, stores
     * the question with those sources and returns the answer message as `pending` (with its sources); the text is written by
     * StreamAnswer. When nothing in the knowledge base is near the question the answer is `no_sources` at once and no model is
     * called. Idempotent on message_id. Permission: knowledge:ai:use.
     * </pre>
     */
    public knowledge.v1.Knowledge.AskResponse ask(knowledge.v1.Knowledge.AskRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAskMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * StreamAnswer writes the answer of a pending (or failed) message and streams it as server-sent events: `delta` events with
     * the text, then one `done` event with the whole message. Reading a finished message answers with `done` at once. Permission: knowledge:ai:use.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * </pre>
     */
    public java.util.Iterator<knowledge.v1.Knowledge.AnswerEvent> streamAnswer(
        knowledge.v1.Knowledge.StreamAnswerRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamAnswerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListConversations lists the caller's own conversations of the workspace, the latest first. Permission: knowledge:ai:use.
     * </pre>
     */
    public knowledge.v1.Knowledge.ListConversationsResponse listConversations(knowledge.v1.Knowledge.ListConversationsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListConversationsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetConversation returns one of the caller's conversations with its messages and their sources. Permission: knowledge:ai:use.
     * </pre>
     */
    public knowledge.v1.Knowledge.GetConversationResponse getConversation(knowledge.v1.Knowledge.GetConversationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConversationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteConversation removes one of the caller's conversations. Permission: knowledge:ai:use.
     * </pre>
     */
    public knowledge.v1.Knowledge.DeleteConversationResponse deleteConversation(knowledge.v1.Knowledge.DeleteConversationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteConversationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Summarize writes a short summary of one item with the model. Permission: knowledge:ai:use.
     * </pre>
     */
    public knowledge.v1.Knowledge.SummarizeResponse summarize(knowledge.v1.Knowledge.SummarizeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSummarizeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SuggestTags proposes tags for an item (existing ones where they fit); nothing is changed until the caller applies them. Permission: knowledge:ai:use.
     * </pre>
     */
    public knowledge.v1.Knowledge.SuggestTagsResponse suggestTags(knowledge.v1.Knowledge.SuggestTagsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSuggestTagsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SemanticSearch finds the passages nearest to a query by meaning and by words, best item first (one passage per item).
     * The query is sent to the embedding provider. Permission: knowledge:ai:use.
     * </pre>
     */
    public knowledge.v1.Knowledge.SemanticSearchResponse semanticSearch(knowledge.v1.Knowledge.SemanticSearchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSemanticSearchMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RelatedItems lists the items whose passages are nearest to the ones of an item (no model is called). Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.RelatedItemsResponse relatedItems(knowledge.v1.Knowledge.RelatedItemsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRelatedItemsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetNote returns the body of a note with its item. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.GetNoteResponse getNote(knowledge.v1.Knowledge.GetNoteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetNoteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateNote saves the title and the body of a note; a stale expected_version is ABORTED with reason version_conflict and the server_version. A change of the body keeps a revision. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.UpdateNoteResponse updateNote(knowledge.v1.Knowledge.UpdateNoteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateNoteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListRevisions lists the revisions of a note, newest first, without their bodies. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.ListRevisionsResponse listRevisions(knowledge.v1.Knowledge.ListRevisionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRevisionsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetRevision returns one revision of a note with its body. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.GetRevisionResponse getRevision(knowledge.v1.Knowledge.GetRevisionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRevisionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateRelation links two live items of the workspace by a person (origin user). The same link again changes nothing; it
     * replaces an AI suggestion for the pair. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.CreateRelationResponse createRelation(knowledge.v1.Knowledge.CreateRelationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateRelationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteRelation removes a link made by a person or suggested by the AI (idempotent). A link that comes from the text of a
     * note (origin content) is changed in the note: FAILED_PRECONDITION. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.DeleteRelationResponse deleteRelation(knowledge.v1.Knowledge.DeleteRelationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteRelationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListRelations lists the links of an item in both directions, with the item at the other end (live items only).
     * Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.ListRelationsResponse listRelations(knowledge.v1.Knowledge.ListRelationsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRelationsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetGraph returns the neighbourhood of an item, up to depth 2 and at most 150 items: the items and the links between them.
     * Filters apply to the items other than the centre. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.GetGraphResponse getGraph(knowledge.v1.Knowledge.GetGraphRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetGraphMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetWorkspaceGraph returns the whole graph of a workspace: its live items, the best linked first, and the links between
     * them, at most 1500 items and 6000 links. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.GetWorkspaceGraphResponse getWorkspaceGraph(knowledge.v1.Knowledge.GetWorkspaceGraphRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetWorkspaceGraphMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SuggestRelations replaces the AI suggestions of an item (origin ai, kind related_to) by the items whose passages are
     * nearest, leaving every link of a person alone. Permission: knowledge:ai:use.
     * </pre>
     */
    public knowledge.v1.Knowledge.SuggestRelationsResponse suggestRelations(knowledge.v1.Knowledge.SuggestRelationsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSuggestRelationsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ExportWorkspace streams a zip of everything live in the workspace: manifest.json (items, tags, collections, the links a person
     * made), the notes as the editor's JSON and as Markdown, the original files of documents and the saved web pages. Books are
     * references: their files stay in the library. The first chunk has the file name. Permission: knowledge:item:read.
     * </pre>
     */
    public java.util.Iterator<knowledge.v1.Knowledge.ExportWorkspaceResponse> exportWorkspace(
        knowledge.v1.Knowledge.ExportWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getExportWorkspaceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListBacklinks lists the live items that link to an item. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.ListBacklinksResponse listBacklinks(knowledge.v1.Knowledge.ListBacklinksRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListBacklinksMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SearchItems searches the titles and the text of the items of a workspace, best match first, with the matching passage. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.SearchItemsResponse searchItems(knowledge.v1.Knowledge.SearchItemsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchItemsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetDocument returns the file facts of a document item and how far its text extraction is. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.GetDocumentResponse getDocument(knowledge.v1.Knowledge.GetDocumentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDocumentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DownloadDocument streams the file (the first chunk has filename, size and content_type). Permission: knowledge:item:read.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    public java.util.Iterator<knowledge.v1.Knowledge.FileChunk> downloadDocument(
        knowledge.v1.Knowledge.DownloadDocumentRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getDownloadDocumentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AddWebPage saves a web address as an item of type web and queues the fetch (the worker downloads the page, keeps a safe
     * copy of its main content and its text). Only http(s) addresses of the public internet work. Idempotent on the id: the
     * same id with the same address returns the stored page. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.AddWebPageResponse addWebPage(knowledge.v1.Knowledge.AddWebPageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddWebPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetWebPage returns a web item with the safe copy of the page and how far the fetch is. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.GetWebPageResponse getWebPage(knowledge.v1.Knowledge.GetWebPageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetWebPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RefreshWebPage queues a new fetch of the address; the old copy stays until the new one arrives. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.RefreshWebPageResponse refreshWebPage(knowledge.v1.Knowledge.RefreshWebPageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRefreshWebPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AddBook puts a book of the caller's library (library service) in the knowledge base as an item of type book and queues the
     * reading of its text. Only books the caller owns can be added; a book is in a workspace once. The file stays in the library;
     * reading, highlights and progress stay in the reader. Idempotent on the id. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.AddBookResponse addBook(knowledge.v1.Knowledge.AddBookRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddBookMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetBook returns a book item with the state of the reading of its text. Permission: knowledge:item:read.
     * </pre>
     */
    public knowledge.v1.Knowledge.GetBookResponse getBook(knowledge.v1.Knowledge.GetBookRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetBookMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RefreshBook queues a new reading of the text of the book. Permission: knowledge:item:write.
     * </pre>
     */
    public knowledge.v1.Knowledge.RefreshBookResponse refreshBook(knowledge.v1.Knowledge.RefreshBookRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRefreshBookMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service KnowledgeService.
   * <pre>
   * KnowledgeService is the personal knowledge base: notes, documents, web pages and books (a reference to a book of the
   * library service) in one library, with tags and collections. Everything belongs to a workspace (the personal one or a
   * family); every request names a workspace_id and the service checks the membership with the workspace service: a
   * caller who is not a member gets NOT_FOUND, as if the workspace did not exist. A workspace member may read and write
   * every item of the workspace (there is no viewer role yet).
   * Safety contract of the writes: the Create calls carry the id (a UUID made by the client) and are idempotent on it;
   * UpdateItem carries a required expected_version (ABORTED with reason VERSION_CONFLICT when stale). Errors carry a stable
   * `reason` (see reasons.json).
   * </pre>
   */
  public static final class KnowledgeServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<KnowledgeServiceFutureStub> {
    private KnowledgeServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KnowledgeServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KnowledgeServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListItems lists the items of a workspace, a page at a time, newest change first. Filters combine with AND. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.ListItemsResponse> listItems(
        knowledge.v1.Knowledge.ListItemsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListItemsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetItem returns one item, also one in the trash. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.GetItemResponse> getItem(
        knowledge.v1.Knowledge.GetItemRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetItemMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateItem adds an item; a second call with the same id returns the stored item. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.CreateItemResponse> createItem(
        knowledge.v1.Knowledge.CreateItemRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateItemMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateItem changes the title, the status or the tags of an item; a stale expected_version is ABORTED. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.UpdateItemResponse> updateItem(
        knowledge.v1.Knowledge.UpdateItemRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateItemMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteItem moves an item to the trash (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.DeleteItemResponse> deleteItem(
        knowledge.v1.Knowledge.DeleteItemRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteItemMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RestoreItem takes an item out of the trash (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.RestoreItemResponse> restoreItem(
        knowledge.v1.Knowledge.RestoreItemRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRestoreItemMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListTags lists the tags of a workspace with the number of live items. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.ListTagsResponse> listTags(
        knowledge.v1.Knowledge.ListTagsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListTagsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateTag adds a tag; idempotent on the id, and on the name (case insensitive: the existing tag is returned). Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.CreateTagResponse> createTag(
        knowledge.v1.Knowledge.CreateTagRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTagMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateTag renames a tag or changes its color. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.UpdateTagResponse> updateTag(
        knowledge.v1.Knowledge.UpdateTagRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTagMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteTag deletes a tag and removes it from its items (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.DeleteTagResponse> deleteTag(
        knowledge.v1.Knowledge.DeleteTagRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteTagMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListCollections lists the collections of a workspace as a flat list ordered by parent and position. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.ListCollectionsResponse> listCollections(
        knowledge.v1.Knowledge.ListCollectionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListCollectionsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateCollection adds a collection (optionally under a parent); idempotent on the id. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.CreateCollectionResponse> createCollection(
        knowledge.v1.Knowledge.CreateCollectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateCollectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateCollection renames, moves or reorders a collection; a move below itself is INVALID_ARGUMENT. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.UpdateCollectionResponse> updateCollection(
        knowledge.v1.Knowledge.UpdateCollectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateCollectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteCollection deletes a collection; its children move up one level and its items stay (idempotent). Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.DeleteCollectionResponse> deleteCollection(
        knowledge.v1.Knowledge.DeleteCollectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteCollectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetItemCollections replaces the collections an item is in. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.SetItemCollectionsResponse> setItemCollections(
        knowledge.v1.Knowledge.SetItemCollectionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetItemCollectionsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RegisterDevice records a browser or app of the caller for sync (a person has at most 20; the oldest unused is replaced).
     * The caller is the only input of the access check, no workspace. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.RegisterDeviceResponse> registerDevice(
        knowledge.v1.Knowledge.RegisterDeviceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRegisterDeviceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RemoveDevice forgets a device of the caller. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.RemoveDeviceResponse> removeDevice(
        knowledge.v1.Knowledge.RemoveDeviceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRemoveDeviceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetSyncStatus tells the position of the change log of a workspace and the devices of the caller. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.GetSyncStatusResponse> getSyncStatus(
        knowledge.v1.Knowledge.GetSyncStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSyncStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Push applies the operations a device made offline, in order. Every operation has an id; one that was applied before
     * answers with the stored result, so a retry is safe. Each result is OK, CONFLICT (stale base_version, with the
     * server_version) or REJECTED (with a reason). Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.PushResponse> push(
        knowledge.v1.Knowledge.PushRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPushMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Pull returns what changed in a workspace after a cursor (the latest state of each entity changed, or its removal).
     * reset is true when the cursor is older than the log kept: read Snapshot instead. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.PullResponse> pull(
        knowledge.v1.Knowledge.PullRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPullMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Snapshot returns the whole workspace a page at a time (items with note bodies, then tags and collections) with the
     * cursor to Pull from afterwards. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.SnapshotResponse> snapshot(
        knowledge.v1.Knowledge.SnapshotRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSnapshotMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Ask puts a question to the assistant: it finds the passages of the workspace (or of the items named) that answer it, stores
     * the question with those sources and returns the answer message as `pending` (with its sources); the text is written by
     * StreamAnswer. When nothing in the knowledge base is near the question the answer is `no_sources` at once and no model is
     * called. Idempotent on message_id. Permission: knowledge:ai:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.AskResponse> ask(
        knowledge.v1.Knowledge.AskRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAskMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListConversations lists the caller's own conversations of the workspace, the latest first. Permission: knowledge:ai:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.ListConversationsResponse> listConversations(
        knowledge.v1.Knowledge.ListConversationsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListConversationsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetConversation returns one of the caller's conversations with its messages and their sources. Permission: knowledge:ai:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.GetConversationResponse> getConversation(
        knowledge.v1.Knowledge.GetConversationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConversationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteConversation removes one of the caller's conversations. Permission: knowledge:ai:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.DeleteConversationResponse> deleteConversation(
        knowledge.v1.Knowledge.DeleteConversationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteConversationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Summarize writes a short summary of one item with the model. Permission: knowledge:ai:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.SummarizeResponse> summarize(
        knowledge.v1.Knowledge.SummarizeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSummarizeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SuggestTags proposes tags for an item (existing ones where they fit); nothing is changed until the caller applies them. Permission: knowledge:ai:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.SuggestTagsResponse> suggestTags(
        knowledge.v1.Knowledge.SuggestTagsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSuggestTagsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SemanticSearch finds the passages nearest to a query by meaning and by words, best item first (one passage per item).
     * The query is sent to the embedding provider. Permission: knowledge:ai:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.SemanticSearchResponse> semanticSearch(
        knowledge.v1.Knowledge.SemanticSearchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSemanticSearchMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RelatedItems lists the items whose passages are nearest to the ones of an item (no model is called). Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.RelatedItemsResponse> relatedItems(
        knowledge.v1.Knowledge.RelatedItemsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRelatedItemsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetNote returns the body of a note with its item. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.GetNoteResponse> getNote(
        knowledge.v1.Knowledge.GetNoteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetNoteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateNote saves the title and the body of a note; a stale expected_version is ABORTED with reason version_conflict and the server_version. A change of the body keeps a revision. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.UpdateNoteResponse> updateNote(
        knowledge.v1.Knowledge.UpdateNoteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateNoteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListRevisions lists the revisions of a note, newest first, without their bodies. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.ListRevisionsResponse> listRevisions(
        knowledge.v1.Knowledge.ListRevisionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRevisionsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetRevision returns one revision of a note with its body. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.GetRevisionResponse> getRevision(
        knowledge.v1.Knowledge.GetRevisionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRevisionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateRelation links two live items of the workspace by a person (origin user). The same link again changes nothing; it
     * replaces an AI suggestion for the pair. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.CreateRelationResponse> createRelation(
        knowledge.v1.Knowledge.CreateRelationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateRelationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteRelation removes a link made by a person or suggested by the AI (idempotent). A link that comes from the text of a
     * note (origin content) is changed in the note: FAILED_PRECONDITION. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.DeleteRelationResponse> deleteRelation(
        knowledge.v1.Knowledge.DeleteRelationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteRelationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListRelations lists the links of an item in both directions, with the item at the other end (live items only).
     * Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.ListRelationsResponse> listRelations(
        knowledge.v1.Knowledge.ListRelationsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRelationsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetGraph returns the neighbourhood of an item, up to depth 2 and at most 150 items: the items and the links between them.
     * Filters apply to the items other than the centre. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.GetGraphResponse> getGraph(
        knowledge.v1.Knowledge.GetGraphRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetGraphMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetWorkspaceGraph returns the whole graph of a workspace: its live items, the best linked first, and the links between
     * them, at most 1500 items and 6000 links. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.GetWorkspaceGraphResponse> getWorkspaceGraph(
        knowledge.v1.Knowledge.GetWorkspaceGraphRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetWorkspaceGraphMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SuggestRelations replaces the AI suggestions of an item (origin ai, kind related_to) by the items whose passages are
     * nearest, leaving every link of a person alone. Permission: knowledge:ai:use.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.SuggestRelationsResponse> suggestRelations(
        knowledge.v1.Knowledge.SuggestRelationsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSuggestRelationsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListBacklinks lists the live items that link to an item. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.ListBacklinksResponse> listBacklinks(
        knowledge.v1.Knowledge.ListBacklinksRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListBacklinksMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SearchItems searches the titles and the text of the items of a workspace, best match first, with the matching passage. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.SearchItemsResponse> searchItems(
        knowledge.v1.Knowledge.SearchItemsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchItemsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetDocument returns the file facts of a document item and how far its text extraction is. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.GetDocumentResponse> getDocument(
        knowledge.v1.Knowledge.GetDocumentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDocumentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AddWebPage saves a web address as an item of type web and queues the fetch (the worker downloads the page, keeps a safe
     * copy of its main content and its text). Only http(s) addresses of the public internet work. Idempotent on the id: the
     * same id with the same address returns the stored page. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.AddWebPageResponse> addWebPage(
        knowledge.v1.Knowledge.AddWebPageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddWebPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetWebPage returns a web item with the safe copy of the page and how far the fetch is. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.GetWebPageResponse> getWebPage(
        knowledge.v1.Knowledge.GetWebPageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetWebPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RefreshWebPage queues a new fetch of the address; the old copy stays until the new one arrives. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.RefreshWebPageResponse> refreshWebPage(
        knowledge.v1.Knowledge.RefreshWebPageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRefreshWebPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AddBook puts a book of the caller's library (library service) in the knowledge base as an item of type book and queues the
     * reading of its text. Only books the caller owns can be added; a book is in a workspace once. The file stays in the library;
     * reading, highlights and progress stay in the reader. Idempotent on the id. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.AddBookResponse> addBook(
        knowledge.v1.Knowledge.AddBookRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddBookMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetBook returns a book item with the state of the reading of its text. Permission: knowledge:item:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.GetBookResponse> getBook(
        knowledge.v1.Knowledge.GetBookRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetBookMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RefreshBook queues a new reading of the text of the book. Permission: knowledge:item:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<knowledge.v1.Knowledge.RefreshBookResponse> refreshBook(
        knowledge.v1.Knowledge.RefreshBookRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRefreshBookMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_ITEMS = 0;
  private static final int METHODID_GET_ITEM = 1;
  private static final int METHODID_CREATE_ITEM = 2;
  private static final int METHODID_UPDATE_ITEM = 3;
  private static final int METHODID_DELETE_ITEM = 4;
  private static final int METHODID_RESTORE_ITEM = 5;
  private static final int METHODID_LIST_TAGS = 6;
  private static final int METHODID_CREATE_TAG = 7;
  private static final int METHODID_UPDATE_TAG = 8;
  private static final int METHODID_DELETE_TAG = 9;
  private static final int METHODID_LIST_COLLECTIONS = 10;
  private static final int METHODID_CREATE_COLLECTION = 11;
  private static final int METHODID_UPDATE_COLLECTION = 12;
  private static final int METHODID_DELETE_COLLECTION = 13;
  private static final int METHODID_SET_ITEM_COLLECTIONS = 14;
  private static final int METHODID_REGISTER_DEVICE = 15;
  private static final int METHODID_REMOVE_DEVICE = 16;
  private static final int METHODID_GET_SYNC_STATUS = 17;
  private static final int METHODID_PUSH = 18;
  private static final int METHODID_PULL = 19;
  private static final int METHODID_SNAPSHOT = 20;
  private static final int METHODID_ASK = 21;
  private static final int METHODID_STREAM_ANSWER = 22;
  private static final int METHODID_LIST_CONVERSATIONS = 23;
  private static final int METHODID_GET_CONVERSATION = 24;
  private static final int METHODID_DELETE_CONVERSATION = 25;
  private static final int METHODID_SUMMARIZE = 26;
  private static final int METHODID_SUGGEST_TAGS = 27;
  private static final int METHODID_SEMANTIC_SEARCH = 28;
  private static final int METHODID_RELATED_ITEMS = 29;
  private static final int METHODID_GET_NOTE = 30;
  private static final int METHODID_UPDATE_NOTE = 31;
  private static final int METHODID_LIST_REVISIONS = 32;
  private static final int METHODID_GET_REVISION = 33;
  private static final int METHODID_CREATE_RELATION = 34;
  private static final int METHODID_DELETE_RELATION = 35;
  private static final int METHODID_LIST_RELATIONS = 36;
  private static final int METHODID_GET_GRAPH = 37;
  private static final int METHODID_GET_WORKSPACE_GRAPH = 38;
  private static final int METHODID_SUGGEST_RELATIONS = 39;
  private static final int METHODID_EXPORT_WORKSPACE = 40;
  private static final int METHODID_LIST_BACKLINKS = 41;
  private static final int METHODID_SEARCH_ITEMS = 42;
  private static final int METHODID_GET_DOCUMENT = 43;
  private static final int METHODID_DOWNLOAD_DOCUMENT = 44;
  private static final int METHODID_ADD_WEB_PAGE = 45;
  private static final int METHODID_GET_WEB_PAGE = 46;
  private static final int METHODID_REFRESH_WEB_PAGE = 47;
  private static final int METHODID_ADD_BOOK = 48;
  private static final int METHODID_GET_BOOK = 49;
  private static final int METHODID_REFRESH_BOOK = 50;
  private static final int METHODID_IMPORT_WORKSPACE = 51;
  private static final int METHODID_UPLOAD_DOCUMENT = 52;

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
        case METHODID_LIST_ITEMS:
          serviceImpl.listItems((knowledge.v1.Knowledge.ListItemsRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListItemsResponse>) responseObserver);
          break;
        case METHODID_GET_ITEM:
          serviceImpl.getItem((knowledge.v1.Knowledge.GetItemRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetItemResponse>) responseObserver);
          break;
        case METHODID_CREATE_ITEM:
          serviceImpl.createItem((knowledge.v1.Knowledge.CreateItemRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.CreateItemResponse>) responseObserver);
          break;
        case METHODID_UPDATE_ITEM:
          serviceImpl.updateItem((knowledge.v1.Knowledge.UpdateItemRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UpdateItemResponse>) responseObserver);
          break;
        case METHODID_DELETE_ITEM:
          serviceImpl.deleteItem((knowledge.v1.Knowledge.DeleteItemRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteItemResponse>) responseObserver);
          break;
        case METHODID_RESTORE_ITEM:
          serviceImpl.restoreItem((knowledge.v1.Knowledge.RestoreItemRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RestoreItemResponse>) responseObserver);
          break;
        case METHODID_LIST_TAGS:
          serviceImpl.listTags((knowledge.v1.Knowledge.ListTagsRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListTagsResponse>) responseObserver);
          break;
        case METHODID_CREATE_TAG:
          serviceImpl.createTag((knowledge.v1.Knowledge.CreateTagRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.CreateTagResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TAG:
          serviceImpl.updateTag((knowledge.v1.Knowledge.UpdateTagRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UpdateTagResponse>) responseObserver);
          break;
        case METHODID_DELETE_TAG:
          serviceImpl.deleteTag((knowledge.v1.Knowledge.DeleteTagRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteTagResponse>) responseObserver);
          break;
        case METHODID_LIST_COLLECTIONS:
          serviceImpl.listCollections((knowledge.v1.Knowledge.ListCollectionsRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListCollectionsResponse>) responseObserver);
          break;
        case METHODID_CREATE_COLLECTION:
          serviceImpl.createCollection((knowledge.v1.Knowledge.CreateCollectionRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.CreateCollectionResponse>) responseObserver);
          break;
        case METHODID_UPDATE_COLLECTION:
          serviceImpl.updateCollection((knowledge.v1.Knowledge.UpdateCollectionRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UpdateCollectionResponse>) responseObserver);
          break;
        case METHODID_DELETE_COLLECTION:
          serviceImpl.deleteCollection((knowledge.v1.Knowledge.DeleteCollectionRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteCollectionResponse>) responseObserver);
          break;
        case METHODID_SET_ITEM_COLLECTIONS:
          serviceImpl.setItemCollections((knowledge.v1.Knowledge.SetItemCollectionsRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SetItemCollectionsResponse>) responseObserver);
          break;
        case METHODID_REGISTER_DEVICE:
          serviceImpl.registerDevice((knowledge.v1.Knowledge.RegisterDeviceRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RegisterDeviceResponse>) responseObserver);
          break;
        case METHODID_REMOVE_DEVICE:
          serviceImpl.removeDevice((knowledge.v1.Knowledge.RemoveDeviceRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RemoveDeviceResponse>) responseObserver);
          break;
        case METHODID_GET_SYNC_STATUS:
          serviceImpl.getSyncStatus((knowledge.v1.Knowledge.GetSyncStatusRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetSyncStatusResponse>) responseObserver);
          break;
        case METHODID_PUSH:
          serviceImpl.push((knowledge.v1.Knowledge.PushRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.PushResponse>) responseObserver);
          break;
        case METHODID_PULL:
          serviceImpl.pull((knowledge.v1.Knowledge.PullRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.PullResponse>) responseObserver);
          break;
        case METHODID_SNAPSHOT:
          serviceImpl.snapshot((knowledge.v1.Knowledge.SnapshotRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SnapshotResponse>) responseObserver);
          break;
        case METHODID_ASK:
          serviceImpl.ask((knowledge.v1.Knowledge.AskRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.AskResponse>) responseObserver);
          break;
        case METHODID_STREAM_ANSWER:
          serviceImpl.streamAnswer((knowledge.v1.Knowledge.StreamAnswerRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.AnswerEvent>) responseObserver);
          break;
        case METHODID_LIST_CONVERSATIONS:
          serviceImpl.listConversations((knowledge.v1.Knowledge.ListConversationsRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListConversationsResponse>) responseObserver);
          break;
        case METHODID_GET_CONVERSATION:
          serviceImpl.getConversation((knowledge.v1.Knowledge.GetConversationRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetConversationResponse>) responseObserver);
          break;
        case METHODID_DELETE_CONVERSATION:
          serviceImpl.deleteConversation((knowledge.v1.Knowledge.DeleteConversationRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteConversationResponse>) responseObserver);
          break;
        case METHODID_SUMMARIZE:
          serviceImpl.summarize((knowledge.v1.Knowledge.SummarizeRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SummarizeResponse>) responseObserver);
          break;
        case METHODID_SUGGEST_TAGS:
          serviceImpl.suggestTags((knowledge.v1.Knowledge.SuggestTagsRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SuggestTagsResponse>) responseObserver);
          break;
        case METHODID_SEMANTIC_SEARCH:
          serviceImpl.semanticSearch((knowledge.v1.Knowledge.SemanticSearchRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SemanticSearchResponse>) responseObserver);
          break;
        case METHODID_RELATED_ITEMS:
          serviceImpl.relatedItems((knowledge.v1.Knowledge.RelatedItemsRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RelatedItemsResponse>) responseObserver);
          break;
        case METHODID_GET_NOTE:
          serviceImpl.getNote((knowledge.v1.Knowledge.GetNoteRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetNoteResponse>) responseObserver);
          break;
        case METHODID_UPDATE_NOTE:
          serviceImpl.updateNote((knowledge.v1.Knowledge.UpdateNoteRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UpdateNoteResponse>) responseObserver);
          break;
        case METHODID_LIST_REVISIONS:
          serviceImpl.listRevisions((knowledge.v1.Knowledge.ListRevisionsRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListRevisionsResponse>) responseObserver);
          break;
        case METHODID_GET_REVISION:
          serviceImpl.getRevision((knowledge.v1.Knowledge.GetRevisionRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetRevisionResponse>) responseObserver);
          break;
        case METHODID_CREATE_RELATION:
          serviceImpl.createRelation((knowledge.v1.Knowledge.CreateRelationRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.CreateRelationResponse>) responseObserver);
          break;
        case METHODID_DELETE_RELATION:
          serviceImpl.deleteRelation((knowledge.v1.Knowledge.DeleteRelationRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.DeleteRelationResponse>) responseObserver);
          break;
        case METHODID_LIST_RELATIONS:
          serviceImpl.listRelations((knowledge.v1.Knowledge.ListRelationsRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListRelationsResponse>) responseObserver);
          break;
        case METHODID_GET_GRAPH:
          serviceImpl.getGraph((knowledge.v1.Knowledge.GetGraphRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetGraphResponse>) responseObserver);
          break;
        case METHODID_GET_WORKSPACE_GRAPH:
          serviceImpl.getWorkspaceGraph((knowledge.v1.Knowledge.GetWorkspaceGraphRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetWorkspaceGraphResponse>) responseObserver);
          break;
        case METHODID_SUGGEST_RELATIONS:
          serviceImpl.suggestRelations((knowledge.v1.Knowledge.SuggestRelationsRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SuggestRelationsResponse>) responseObserver);
          break;
        case METHODID_EXPORT_WORKSPACE:
          serviceImpl.exportWorkspace((knowledge.v1.Knowledge.ExportWorkspaceRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ExportWorkspaceResponse>) responseObserver);
          break;
        case METHODID_LIST_BACKLINKS:
          serviceImpl.listBacklinks((knowledge.v1.Knowledge.ListBacklinksRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ListBacklinksResponse>) responseObserver);
          break;
        case METHODID_SEARCH_ITEMS:
          serviceImpl.searchItems((knowledge.v1.Knowledge.SearchItemsRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.SearchItemsResponse>) responseObserver);
          break;
        case METHODID_GET_DOCUMENT:
          serviceImpl.getDocument((knowledge.v1.Knowledge.GetDocumentRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetDocumentResponse>) responseObserver);
          break;
        case METHODID_DOWNLOAD_DOCUMENT:
          serviceImpl.downloadDocument((knowledge.v1.Knowledge.DownloadDocumentRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.FileChunk>) responseObserver);
          break;
        case METHODID_ADD_WEB_PAGE:
          serviceImpl.addWebPage((knowledge.v1.Knowledge.AddWebPageRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.AddWebPageResponse>) responseObserver);
          break;
        case METHODID_GET_WEB_PAGE:
          serviceImpl.getWebPage((knowledge.v1.Knowledge.GetWebPageRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetWebPageResponse>) responseObserver);
          break;
        case METHODID_REFRESH_WEB_PAGE:
          serviceImpl.refreshWebPage((knowledge.v1.Knowledge.RefreshWebPageRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RefreshWebPageResponse>) responseObserver);
          break;
        case METHODID_ADD_BOOK:
          serviceImpl.addBook((knowledge.v1.Knowledge.AddBookRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.AddBookResponse>) responseObserver);
          break;
        case METHODID_GET_BOOK:
          serviceImpl.getBook((knowledge.v1.Knowledge.GetBookRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.GetBookResponse>) responseObserver);
          break;
        case METHODID_REFRESH_BOOK:
          serviceImpl.refreshBook((knowledge.v1.Knowledge.RefreshBookRequest) request,
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.RefreshBookResponse>) responseObserver);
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
        case METHODID_IMPORT_WORKSPACE:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.importWorkspace(
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.ImportWorkspaceResponse>) responseObserver);
        case METHODID_UPLOAD_DOCUMENT:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.uploadDocument(
              (io.grpc.stub.StreamObserver<knowledge.v1.Knowledge.UploadDocumentResponse>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getListItemsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.ListItemsRequest,
              knowledge.v1.Knowledge.ListItemsResponse>(
                service, METHODID_LIST_ITEMS)))
        .addMethod(
          getGetItemMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.GetItemRequest,
              knowledge.v1.Knowledge.GetItemResponse>(
                service, METHODID_GET_ITEM)))
        .addMethod(
          getCreateItemMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.CreateItemRequest,
              knowledge.v1.Knowledge.CreateItemResponse>(
                service, METHODID_CREATE_ITEM)))
        .addMethod(
          getUpdateItemMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.UpdateItemRequest,
              knowledge.v1.Knowledge.UpdateItemResponse>(
                service, METHODID_UPDATE_ITEM)))
        .addMethod(
          getDeleteItemMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.DeleteItemRequest,
              knowledge.v1.Knowledge.DeleteItemResponse>(
                service, METHODID_DELETE_ITEM)))
        .addMethod(
          getRestoreItemMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.RestoreItemRequest,
              knowledge.v1.Knowledge.RestoreItemResponse>(
                service, METHODID_RESTORE_ITEM)))
        .addMethod(
          getListTagsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.ListTagsRequest,
              knowledge.v1.Knowledge.ListTagsResponse>(
                service, METHODID_LIST_TAGS)))
        .addMethod(
          getCreateTagMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.CreateTagRequest,
              knowledge.v1.Knowledge.CreateTagResponse>(
                service, METHODID_CREATE_TAG)))
        .addMethod(
          getUpdateTagMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.UpdateTagRequest,
              knowledge.v1.Knowledge.UpdateTagResponse>(
                service, METHODID_UPDATE_TAG)))
        .addMethod(
          getDeleteTagMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.DeleteTagRequest,
              knowledge.v1.Knowledge.DeleteTagResponse>(
                service, METHODID_DELETE_TAG)))
        .addMethod(
          getListCollectionsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.ListCollectionsRequest,
              knowledge.v1.Knowledge.ListCollectionsResponse>(
                service, METHODID_LIST_COLLECTIONS)))
        .addMethod(
          getCreateCollectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.CreateCollectionRequest,
              knowledge.v1.Knowledge.CreateCollectionResponse>(
                service, METHODID_CREATE_COLLECTION)))
        .addMethod(
          getUpdateCollectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.UpdateCollectionRequest,
              knowledge.v1.Knowledge.UpdateCollectionResponse>(
                service, METHODID_UPDATE_COLLECTION)))
        .addMethod(
          getDeleteCollectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.DeleteCollectionRequest,
              knowledge.v1.Knowledge.DeleteCollectionResponse>(
                service, METHODID_DELETE_COLLECTION)))
        .addMethod(
          getSetItemCollectionsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.SetItemCollectionsRequest,
              knowledge.v1.Knowledge.SetItemCollectionsResponse>(
                service, METHODID_SET_ITEM_COLLECTIONS)))
        .addMethod(
          getRegisterDeviceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.RegisterDeviceRequest,
              knowledge.v1.Knowledge.RegisterDeviceResponse>(
                service, METHODID_REGISTER_DEVICE)))
        .addMethod(
          getRemoveDeviceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.RemoveDeviceRequest,
              knowledge.v1.Knowledge.RemoveDeviceResponse>(
                service, METHODID_REMOVE_DEVICE)))
        .addMethod(
          getGetSyncStatusMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.GetSyncStatusRequest,
              knowledge.v1.Knowledge.GetSyncStatusResponse>(
                service, METHODID_GET_SYNC_STATUS)))
        .addMethod(
          getPushMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.PushRequest,
              knowledge.v1.Knowledge.PushResponse>(
                service, METHODID_PUSH)))
        .addMethod(
          getPullMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.PullRequest,
              knowledge.v1.Knowledge.PullResponse>(
                service, METHODID_PULL)))
        .addMethod(
          getSnapshotMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.SnapshotRequest,
              knowledge.v1.Knowledge.SnapshotResponse>(
                service, METHODID_SNAPSHOT)))
        .addMethod(
          getAskMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.AskRequest,
              knowledge.v1.Knowledge.AskResponse>(
                service, METHODID_ASK)))
        .addMethod(
          getStreamAnswerMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.StreamAnswerRequest,
              knowledge.v1.Knowledge.AnswerEvent>(
                service, METHODID_STREAM_ANSWER)))
        .addMethod(
          getListConversationsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.ListConversationsRequest,
              knowledge.v1.Knowledge.ListConversationsResponse>(
                service, METHODID_LIST_CONVERSATIONS)))
        .addMethod(
          getGetConversationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.GetConversationRequest,
              knowledge.v1.Knowledge.GetConversationResponse>(
                service, METHODID_GET_CONVERSATION)))
        .addMethod(
          getDeleteConversationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.DeleteConversationRequest,
              knowledge.v1.Knowledge.DeleteConversationResponse>(
                service, METHODID_DELETE_CONVERSATION)))
        .addMethod(
          getSummarizeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.SummarizeRequest,
              knowledge.v1.Knowledge.SummarizeResponse>(
                service, METHODID_SUMMARIZE)))
        .addMethod(
          getSuggestTagsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.SuggestTagsRequest,
              knowledge.v1.Knowledge.SuggestTagsResponse>(
                service, METHODID_SUGGEST_TAGS)))
        .addMethod(
          getSemanticSearchMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.SemanticSearchRequest,
              knowledge.v1.Knowledge.SemanticSearchResponse>(
                service, METHODID_SEMANTIC_SEARCH)))
        .addMethod(
          getRelatedItemsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.RelatedItemsRequest,
              knowledge.v1.Knowledge.RelatedItemsResponse>(
                service, METHODID_RELATED_ITEMS)))
        .addMethod(
          getGetNoteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.GetNoteRequest,
              knowledge.v1.Knowledge.GetNoteResponse>(
                service, METHODID_GET_NOTE)))
        .addMethod(
          getUpdateNoteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.UpdateNoteRequest,
              knowledge.v1.Knowledge.UpdateNoteResponse>(
                service, METHODID_UPDATE_NOTE)))
        .addMethod(
          getListRevisionsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.ListRevisionsRequest,
              knowledge.v1.Knowledge.ListRevisionsResponse>(
                service, METHODID_LIST_REVISIONS)))
        .addMethod(
          getGetRevisionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.GetRevisionRequest,
              knowledge.v1.Knowledge.GetRevisionResponse>(
                service, METHODID_GET_REVISION)))
        .addMethod(
          getCreateRelationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.CreateRelationRequest,
              knowledge.v1.Knowledge.CreateRelationResponse>(
                service, METHODID_CREATE_RELATION)))
        .addMethod(
          getDeleteRelationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.DeleteRelationRequest,
              knowledge.v1.Knowledge.DeleteRelationResponse>(
                service, METHODID_DELETE_RELATION)))
        .addMethod(
          getListRelationsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.ListRelationsRequest,
              knowledge.v1.Knowledge.ListRelationsResponse>(
                service, METHODID_LIST_RELATIONS)))
        .addMethod(
          getGetGraphMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.GetGraphRequest,
              knowledge.v1.Knowledge.GetGraphResponse>(
                service, METHODID_GET_GRAPH)))
        .addMethod(
          getGetWorkspaceGraphMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.GetWorkspaceGraphRequest,
              knowledge.v1.Knowledge.GetWorkspaceGraphResponse>(
                service, METHODID_GET_WORKSPACE_GRAPH)))
        .addMethod(
          getSuggestRelationsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.SuggestRelationsRequest,
              knowledge.v1.Knowledge.SuggestRelationsResponse>(
                service, METHODID_SUGGEST_RELATIONS)))
        .addMethod(
          getExportWorkspaceMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.ExportWorkspaceRequest,
              knowledge.v1.Knowledge.ExportWorkspaceResponse>(
                service, METHODID_EXPORT_WORKSPACE)))
        .addMethod(
          getImportWorkspaceMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.ImportWorkspaceRequest,
              knowledge.v1.Knowledge.ImportWorkspaceResponse>(
                service, METHODID_IMPORT_WORKSPACE)))
        .addMethod(
          getListBacklinksMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.ListBacklinksRequest,
              knowledge.v1.Knowledge.ListBacklinksResponse>(
                service, METHODID_LIST_BACKLINKS)))
        .addMethod(
          getSearchItemsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.SearchItemsRequest,
              knowledge.v1.Knowledge.SearchItemsResponse>(
                service, METHODID_SEARCH_ITEMS)))
        .addMethod(
          getUploadDocumentMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.UploadDocumentRequest,
              knowledge.v1.Knowledge.UploadDocumentResponse>(
                service, METHODID_UPLOAD_DOCUMENT)))
        .addMethod(
          getGetDocumentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.GetDocumentRequest,
              knowledge.v1.Knowledge.GetDocumentResponse>(
                service, METHODID_GET_DOCUMENT)))
        .addMethod(
          getDownloadDocumentMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.DownloadDocumentRequest,
              knowledge.v1.Knowledge.FileChunk>(
                service, METHODID_DOWNLOAD_DOCUMENT)))
        .addMethod(
          getAddWebPageMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.AddWebPageRequest,
              knowledge.v1.Knowledge.AddWebPageResponse>(
                service, METHODID_ADD_WEB_PAGE)))
        .addMethod(
          getGetWebPageMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.GetWebPageRequest,
              knowledge.v1.Knowledge.GetWebPageResponse>(
                service, METHODID_GET_WEB_PAGE)))
        .addMethod(
          getRefreshWebPageMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.RefreshWebPageRequest,
              knowledge.v1.Knowledge.RefreshWebPageResponse>(
                service, METHODID_REFRESH_WEB_PAGE)))
        .addMethod(
          getAddBookMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.AddBookRequest,
              knowledge.v1.Knowledge.AddBookResponse>(
                service, METHODID_ADD_BOOK)))
        .addMethod(
          getGetBookMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.GetBookRequest,
              knowledge.v1.Knowledge.GetBookResponse>(
                service, METHODID_GET_BOOK)))
        .addMethod(
          getRefreshBookMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              knowledge.v1.Knowledge.RefreshBookRequest,
              knowledge.v1.Knowledge.RefreshBookResponse>(
                service, METHODID_REFRESH_BOOK)))
        .build();
  }

  private static abstract class KnowledgeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    KnowledgeServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return knowledge.v1.Knowledge.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("KnowledgeService");
    }
  }

  private static final class KnowledgeServiceFileDescriptorSupplier
      extends KnowledgeServiceBaseDescriptorSupplier {
    KnowledgeServiceFileDescriptorSupplier() {}
  }

  private static final class KnowledgeServiceMethodDescriptorSupplier
      extends KnowledgeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    KnowledgeServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (KnowledgeServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new KnowledgeServiceFileDescriptorSupplier())
              .addMethod(getListItemsMethod())
              .addMethod(getGetItemMethod())
              .addMethod(getCreateItemMethod())
              .addMethod(getUpdateItemMethod())
              .addMethod(getDeleteItemMethod())
              .addMethod(getRestoreItemMethod())
              .addMethod(getListTagsMethod())
              .addMethod(getCreateTagMethod())
              .addMethod(getUpdateTagMethod())
              .addMethod(getDeleteTagMethod())
              .addMethod(getListCollectionsMethod())
              .addMethod(getCreateCollectionMethod())
              .addMethod(getUpdateCollectionMethod())
              .addMethod(getDeleteCollectionMethod())
              .addMethod(getSetItemCollectionsMethod())
              .addMethod(getRegisterDeviceMethod())
              .addMethod(getRemoveDeviceMethod())
              .addMethod(getGetSyncStatusMethod())
              .addMethod(getPushMethod())
              .addMethod(getPullMethod())
              .addMethod(getSnapshotMethod())
              .addMethod(getAskMethod())
              .addMethod(getStreamAnswerMethod())
              .addMethod(getListConversationsMethod())
              .addMethod(getGetConversationMethod())
              .addMethod(getDeleteConversationMethod())
              .addMethod(getSummarizeMethod())
              .addMethod(getSuggestTagsMethod())
              .addMethod(getSemanticSearchMethod())
              .addMethod(getRelatedItemsMethod())
              .addMethod(getGetNoteMethod())
              .addMethod(getUpdateNoteMethod())
              .addMethod(getListRevisionsMethod())
              .addMethod(getGetRevisionMethod())
              .addMethod(getCreateRelationMethod())
              .addMethod(getDeleteRelationMethod())
              .addMethod(getListRelationsMethod())
              .addMethod(getGetGraphMethod())
              .addMethod(getGetWorkspaceGraphMethod())
              .addMethod(getSuggestRelationsMethod())
              .addMethod(getExportWorkspaceMethod())
              .addMethod(getImportWorkspaceMethod())
              .addMethod(getListBacklinksMethod())
              .addMethod(getSearchItemsMethod())
              .addMethod(getUploadDocumentMethod())
              .addMethod(getGetDocumentMethod())
              .addMethod(getDownloadDocumentMethod())
              .addMethod(getAddWebPageMethod())
              .addMethod(getGetWebPageMethod())
              .addMethod(getRefreshWebPageMethod())
              .addMethod(getAddBookMethod())
              .addMethod(getGetBookMethod())
              .addMethod(getRefreshBookMethod())
              .build();
        }
      }
    }
    return result;
  }
}
