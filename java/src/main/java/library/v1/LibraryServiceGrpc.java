package library.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * LibraryService keeps the ebooks (EPUB, PDF and MOBI/AZW3 without DRM) of the users, what they read of them (position, highlights, notes, time) and who
 * they share them with. A file is stored once, by the sha256 of its content (the blob); a user holds a book (an entry of the
 * own library) that points at a blob, so a second upload or a share costs no disk. The owner of the storage quota is the user who
 * uploaded the blob first (the payer). The reading state belongs to the user and the blob, not to the entry, so it survives a
 * revoked share and an entry saved later.
 * Codes are lowercase strings:
 *   format: epub | pdf | mobi (a Kindle book without DRM: .mobi or .azw3)          origin: uploaded | shared          state: active | revoked
 *   annotation kind: highlight | note | bookmark
 *   share status: pending | accepted | declined | revoked
 * A locator is JSON: {"type":"epub-cfi","cfi":"epubcfi(...)"} or {"type":"pdf","page":N,"rects":[[x,y,w,h]...]} with the
 * rectangles normalised 0..1 on the page. Errors carry a stable `reason` (see reasons.json of the service) and params.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: library/v1/library.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class LibraryServiceGrpc {

  private LibraryServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "library.v1.LibraryService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<library.v1.Library.UploadBookRequest,
      library.v1.Library.UploadBookResponse> getUploadBookMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UploadBook",
      requestType = library.v1.Library.UploadBookRequest.class,
      responseType = library.v1.Library.UploadBookResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<library.v1.Library.UploadBookRequest,
      library.v1.Library.UploadBookResponse> getUploadBookMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.UploadBookRequest, library.v1.Library.UploadBookResponse> getUploadBookMethod;
    if ((getUploadBookMethod = LibraryServiceGrpc.getUploadBookMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getUploadBookMethod = LibraryServiceGrpc.getUploadBookMethod) == null) {
          LibraryServiceGrpc.getUploadBookMethod = getUploadBookMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.UploadBookRequest, library.v1.Library.UploadBookResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UploadBook"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.UploadBookRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.UploadBookResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("UploadBook"))
              .build();
        }
      }
    }
    return getUploadBookMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.ListShelfRequest,
      library.v1.Library.ListShelfResponse> getListShelfMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListShelf",
      requestType = library.v1.Library.ListShelfRequest.class,
      responseType = library.v1.Library.ListShelfResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.ListShelfRequest,
      library.v1.Library.ListShelfResponse> getListShelfMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.ListShelfRequest, library.v1.Library.ListShelfResponse> getListShelfMethod;
    if ((getListShelfMethod = LibraryServiceGrpc.getListShelfMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getListShelfMethod = LibraryServiceGrpc.getListShelfMethod) == null) {
          LibraryServiceGrpc.getListShelfMethod = getListShelfMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.ListShelfRequest, library.v1.Library.ListShelfResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListShelf"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ListShelfRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ListShelfResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("ListShelf"))
              .build();
        }
      }
    }
    return getListShelfMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.GetBookRequest,
      library.v1.Library.GetBookResponse> getGetBookMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetBook",
      requestType = library.v1.Library.GetBookRequest.class,
      responseType = library.v1.Library.GetBookResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.GetBookRequest,
      library.v1.Library.GetBookResponse> getGetBookMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.GetBookRequest, library.v1.Library.GetBookResponse> getGetBookMethod;
    if ((getGetBookMethod = LibraryServiceGrpc.getGetBookMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getGetBookMethod = LibraryServiceGrpc.getGetBookMethod) == null) {
          LibraryServiceGrpc.getGetBookMethod = getGetBookMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.GetBookRequest, library.v1.Library.GetBookResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetBook"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetBookRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetBookResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("GetBook"))
              .build();
        }
      }
    }
    return getGetBookMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.UpdateBookRequest,
      library.v1.Library.UpdateBookResponse> getUpdateBookMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateBook",
      requestType = library.v1.Library.UpdateBookRequest.class,
      responseType = library.v1.Library.UpdateBookResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.UpdateBookRequest,
      library.v1.Library.UpdateBookResponse> getUpdateBookMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.UpdateBookRequest, library.v1.Library.UpdateBookResponse> getUpdateBookMethod;
    if ((getUpdateBookMethod = LibraryServiceGrpc.getUpdateBookMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getUpdateBookMethod = LibraryServiceGrpc.getUpdateBookMethod) == null) {
          LibraryServiceGrpc.getUpdateBookMethod = getUpdateBookMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.UpdateBookRequest, library.v1.Library.UpdateBookResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateBook"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.UpdateBookRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.UpdateBookResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("UpdateBook"))
              .build();
        }
      }
    }
    return getUpdateBookMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.SetBookCoverRequest,
      library.v1.Library.SetBookCoverResponse> getSetBookCoverMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetBookCover",
      requestType = library.v1.Library.SetBookCoverRequest.class,
      responseType = library.v1.Library.SetBookCoverResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<library.v1.Library.SetBookCoverRequest,
      library.v1.Library.SetBookCoverResponse> getSetBookCoverMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.SetBookCoverRequest, library.v1.Library.SetBookCoverResponse> getSetBookCoverMethod;
    if ((getSetBookCoverMethod = LibraryServiceGrpc.getSetBookCoverMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getSetBookCoverMethod = LibraryServiceGrpc.getSetBookCoverMethod) == null) {
          LibraryServiceGrpc.getSetBookCoverMethod = getSetBookCoverMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.SetBookCoverRequest, library.v1.Library.SetBookCoverResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetBookCover"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.SetBookCoverRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.SetBookCoverResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("SetBookCover"))
              .build();
        }
      }
    }
    return getSetBookCoverMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.RemoveBookCoverRequest,
      library.v1.Library.RemoveBookCoverResponse> getRemoveBookCoverMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RemoveBookCover",
      requestType = library.v1.Library.RemoveBookCoverRequest.class,
      responseType = library.v1.Library.RemoveBookCoverResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.RemoveBookCoverRequest,
      library.v1.Library.RemoveBookCoverResponse> getRemoveBookCoverMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.RemoveBookCoverRequest, library.v1.Library.RemoveBookCoverResponse> getRemoveBookCoverMethod;
    if ((getRemoveBookCoverMethod = LibraryServiceGrpc.getRemoveBookCoverMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getRemoveBookCoverMethod = LibraryServiceGrpc.getRemoveBookCoverMethod) == null) {
          LibraryServiceGrpc.getRemoveBookCoverMethod = getRemoveBookCoverMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.RemoveBookCoverRequest, library.v1.Library.RemoveBookCoverResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RemoveBookCover"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RemoveBookCoverRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RemoveBookCoverResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("RemoveBookCover"))
              .build();
        }
      }
    }
    return getRemoveBookCoverMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.SetBookFavoriteRequest,
      library.v1.Library.SetBookFavoriteResponse> getSetBookFavoriteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetBookFavorite",
      requestType = library.v1.Library.SetBookFavoriteRequest.class,
      responseType = library.v1.Library.SetBookFavoriteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.SetBookFavoriteRequest,
      library.v1.Library.SetBookFavoriteResponse> getSetBookFavoriteMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.SetBookFavoriteRequest, library.v1.Library.SetBookFavoriteResponse> getSetBookFavoriteMethod;
    if ((getSetBookFavoriteMethod = LibraryServiceGrpc.getSetBookFavoriteMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getSetBookFavoriteMethod = LibraryServiceGrpc.getSetBookFavoriteMethod) == null) {
          LibraryServiceGrpc.getSetBookFavoriteMethod = getSetBookFavoriteMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.SetBookFavoriteRequest, library.v1.Library.SetBookFavoriteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetBookFavorite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.SetBookFavoriteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.SetBookFavoriteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("SetBookFavorite"))
              .build();
        }
      }
    }
    return getSetBookFavoriteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.DeleteBookRequest,
      library.v1.Library.DeleteBookResponse> getDeleteBookMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteBook",
      requestType = library.v1.Library.DeleteBookRequest.class,
      responseType = library.v1.Library.DeleteBookResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.DeleteBookRequest,
      library.v1.Library.DeleteBookResponse> getDeleteBookMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.DeleteBookRequest, library.v1.Library.DeleteBookResponse> getDeleteBookMethod;
    if ((getDeleteBookMethod = LibraryServiceGrpc.getDeleteBookMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getDeleteBookMethod = LibraryServiceGrpc.getDeleteBookMethod) == null) {
          LibraryServiceGrpc.getDeleteBookMethod = getDeleteBookMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.DeleteBookRequest, library.v1.Library.DeleteBookResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteBook"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.DeleteBookRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.DeleteBookResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("DeleteBook"))
              .build();
        }
      }
    }
    return getDeleteBookMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.CreateFileUrlRequest,
      library.v1.Library.CreateFileUrlResponse> getCreateFileUrlMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateFileUrl",
      requestType = library.v1.Library.CreateFileUrlRequest.class,
      responseType = library.v1.Library.CreateFileUrlResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.CreateFileUrlRequest,
      library.v1.Library.CreateFileUrlResponse> getCreateFileUrlMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.CreateFileUrlRequest, library.v1.Library.CreateFileUrlResponse> getCreateFileUrlMethod;
    if ((getCreateFileUrlMethod = LibraryServiceGrpc.getCreateFileUrlMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getCreateFileUrlMethod = LibraryServiceGrpc.getCreateFileUrlMethod) == null) {
          LibraryServiceGrpc.getCreateFileUrlMethod = getCreateFileUrlMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.CreateFileUrlRequest, library.v1.Library.CreateFileUrlResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateFileUrl"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.CreateFileUrlRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.CreateFileUrlResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("CreateFileUrl"))
              .build();
        }
      }
    }
    return getCreateFileUrlMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.GetBookForKnowledgeRequest,
      library.v1.Library.GetBookForKnowledgeResponse> getGetBookForKnowledgeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetBookForKnowledge",
      requestType = library.v1.Library.GetBookForKnowledgeRequest.class,
      responseType = library.v1.Library.GetBookForKnowledgeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.GetBookForKnowledgeRequest,
      library.v1.Library.GetBookForKnowledgeResponse> getGetBookForKnowledgeMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.GetBookForKnowledgeRequest, library.v1.Library.GetBookForKnowledgeResponse> getGetBookForKnowledgeMethod;
    if ((getGetBookForKnowledgeMethod = LibraryServiceGrpc.getGetBookForKnowledgeMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getGetBookForKnowledgeMethod = LibraryServiceGrpc.getGetBookForKnowledgeMethod) == null) {
          LibraryServiceGrpc.getGetBookForKnowledgeMethod = getGetBookForKnowledgeMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.GetBookForKnowledgeRequest, library.v1.Library.GetBookForKnowledgeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetBookForKnowledge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetBookForKnowledgeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetBookForKnowledgeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("GetBookForKnowledge"))
              .build();
        }
      }
    }
    return getGetBookForKnowledgeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.ShareToWorkspaceRequest,
      library.v1.Library.ShareToWorkspaceResponse> getShareToWorkspaceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ShareToWorkspace",
      requestType = library.v1.Library.ShareToWorkspaceRequest.class,
      responseType = library.v1.Library.ShareToWorkspaceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.ShareToWorkspaceRequest,
      library.v1.Library.ShareToWorkspaceResponse> getShareToWorkspaceMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.ShareToWorkspaceRequest, library.v1.Library.ShareToWorkspaceResponse> getShareToWorkspaceMethod;
    if ((getShareToWorkspaceMethod = LibraryServiceGrpc.getShareToWorkspaceMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getShareToWorkspaceMethod = LibraryServiceGrpc.getShareToWorkspaceMethod) == null) {
          LibraryServiceGrpc.getShareToWorkspaceMethod = getShareToWorkspaceMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.ShareToWorkspaceRequest, library.v1.Library.ShareToWorkspaceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ShareToWorkspace"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ShareToWorkspaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ShareToWorkspaceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("ShareToWorkspace"))
              .build();
        }
      }
    }
    return getShareToWorkspaceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.UnshareFromWorkspaceRequest,
      library.v1.Library.UnshareFromWorkspaceResponse> getUnshareFromWorkspaceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UnshareFromWorkspace",
      requestType = library.v1.Library.UnshareFromWorkspaceRequest.class,
      responseType = library.v1.Library.UnshareFromWorkspaceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.UnshareFromWorkspaceRequest,
      library.v1.Library.UnshareFromWorkspaceResponse> getUnshareFromWorkspaceMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.UnshareFromWorkspaceRequest, library.v1.Library.UnshareFromWorkspaceResponse> getUnshareFromWorkspaceMethod;
    if ((getUnshareFromWorkspaceMethod = LibraryServiceGrpc.getUnshareFromWorkspaceMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getUnshareFromWorkspaceMethod = LibraryServiceGrpc.getUnshareFromWorkspaceMethod) == null) {
          LibraryServiceGrpc.getUnshareFromWorkspaceMethod = getUnshareFromWorkspaceMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.UnshareFromWorkspaceRequest, library.v1.Library.UnshareFromWorkspaceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnshareFromWorkspace"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.UnshareFromWorkspaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.UnshareFromWorkspaceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("UnshareFromWorkspace"))
              .build();
        }
      }
    }
    return getUnshareFromWorkspaceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.SaveToMyLibraryRequest,
      library.v1.Library.SaveToMyLibraryResponse> getSaveToMyLibraryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveToMyLibrary",
      requestType = library.v1.Library.SaveToMyLibraryRequest.class,
      responseType = library.v1.Library.SaveToMyLibraryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.SaveToMyLibraryRequest,
      library.v1.Library.SaveToMyLibraryResponse> getSaveToMyLibraryMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.SaveToMyLibraryRequest, library.v1.Library.SaveToMyLibraryResponse> getSaveToMyLibraryMethod;
    if ((getSaveToMyLibraryMethod = LibraryServiceGrpc.getSaveToMyLibraryMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getSaveToMyLibraryMethod = LibraryServiceGrpc.getSaveToMyLibraryMethod) == null) {
          LibraryServiceGrpc.getSaveToMyLibraryMethod = getSaveToMyLibraryMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.SaveToMyLibraryRequest, library.v1.Library.SaveToMyLibraryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveToMyLibrary"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.SaveToMyLibraryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.SaveToMyLibraryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("SaveToMyLibrary"))
              .build();
        }
      }
    }
    return getSaveToMyLibraryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.GetPositionRequest,
      library.v1.Library.GetPositionResponse> getGetPositionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPosition",
      requestType = library.v1.Library.GetPositionRequest.class,
      responseType = library.v1.Library.GetPositionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.GetPositionRequest,
      library.v1.Library.GetPositionResponse> getGetPositionMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.GetPositionRequest, library.v1.Library.GetPositionResponse> getGetPositionMethod;
    if ((getGetPositionMethod = LibraryServiceGrpc.getGetPositionMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getGetPositionMethod = LibraryServiceGrpc.getGetPositionMethod) == null) {
          LibraryServiceGrpc.getGetPositionMethod = getGetPositionMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.GetPositionRequest, library.v1.Library.GetPositionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPosition"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetPositionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetPositionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("GetPosition"))
              .build();
        }
      }
    }
    return getGetPositionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.PutPositionRequest,
      library.v1.Library.PutPositionResponse> getPutPositionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PutPosition",
      requestType = library.v1.Library.PutPositionRequest.class,
      responseType = library.v1.Library.PutPositionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.PutPositionRequest,
      library.v1.Library.PutPositionResponse> getPutPositionMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.PutPositionRequest, library.v1.Library.PutPositionResponse> getPutPositionMethod;
    if ((getPutPositionMethod = LibraryServiceGrpc.getPutPositionMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getPutPositionMethod = LibraryServiceGrpc.getPutPositionMethod) == null) {
          LibraryServiceGrpc.getPutPositionMethod = getPutPositionMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.PutPositionRequest, library.v1.Library.PutPositionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PutPosition"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.PutPositionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.PutPositionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("PutPosition"))
              .build();
        }
      }
    }
    return getPutPositionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.ListPositionsRequest,
      library.v1.Library.ListPositionsResponse> getListPositionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPositions",
      requestType = library.v1.Library.ListPositionsRequest.class,
      responseType = library.v1.Library.ListPositionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.ListPositionsRequest,
      library.v1.Library.ListPositionsResponse> getListPositionsMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.ListPositionsRequest, library.v1.Library.ListPositionsResponse> getListPositionsMethod;
    if ((getListPositionsMethod = LibraryServiceGrpc.getListPositionsMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getListPositionsMethod = LibraryServiceGrpc.getListPositionsMethod) == null) {
          LibraryServiceGrpc.getListPositionsMethod = getListPositionsMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.ListPositionsRequest, library.v1.Library.ListPositionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPositions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ListPositionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ListPositionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("ListPositions"))
              .build();
        }
      }
    }
    return getListPositionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.ListAnnotationsRequest,
      library.v1.Library.ListAnnotationsResponse> getListAnnotationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListAnnotations",
      requestType = library.v1.Library.ListAnnotationsRequest.class,
      responseType = library.v1.Library.ListAnnotationsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.ListAnnotationsRequest,
      library.v1.Library.ListAnnotationsResponse> getListAnnotationsMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.ListAnnotationsRequest, library.v1.Library.ListAnnotationsResponse> getListAnnotationsMethod;
    if ((getListAnnotationsMethod = LibraryServiceGrpc.getListAnnotationsMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getListAnnotationsMethod = LibraryServiceGrpc.getListAnnotationsMethod) == null) {
          LibraryServiceGrpc.getListAnnotationsMethod = getListAnnotationsMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.ListAnnotationsRequest, library.v1.Library.ListAnnotationsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListAnnotations"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ListAnnotationsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ListAnnotationsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("ListAnnotations"))
              .build();
        }
      }
    }
    return getListAnnotationsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.UpsertAnnotationsRequest,
      library.v1.Library.UpsertAnnotationsResponse> getUpsertAnnotationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpsertAnnotations",
      requestType = library.v1.Library.UpsertAnnotationsRequest.class,
      responseType = library.v1.Library.UpsertAnnotationsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.UpsertAnnotationsRequest,
      library.v1.Library.UpsertAnnotationsResponse> getUpsertAnnotationsMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.UpsertAnnotationsRequest, library.v1.Library.UpsertAnnotationsResponse> getUpsertAnnotationsMethod;
    if ((getUpsertAnnotationsMethod = LibraryServiceGrpc.getUpsertAnnotationsMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getUpsertAnnotationsMethod = LibraryServiceGrpc.getUpsertAnnotationsMethod) == null) {
          LibraryServiceGrpc.getUpsertAnnotationsMethod = getUpsertAnnotationsMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.UpsertAnnotationsRequest, library.v1.Library.UpsertAnnotationsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpsertAnnotations"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.UpsertAnnotationsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.UpsertAnnotationsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("UpsertAnnotations"))
              .build();
        }
      }
    }
    return getUpsertAnnotationsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.RecordSessionsRequest,
      library.v1.Library.RecordSessionsResponse> getRecordSessionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RecordSessions",
      requestType = library.v1.Library.RecordSessionsRequest.class,
      responseType = library.v1.Library.RecordSessionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.RecordSessionsRequest,
      library.v1.Library.RecordSessionsResponse> getRecordSessionsMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.RecordSessionsRequest, library.v1.Library.RecordSessionsResponse> getRecordSessionsMethod;
    if ((getRecordSessionsMethod = LibraryServiceGrpc.getRecordSessionsMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getRecordSessionsMethod = LibraryServiceGrpc.getRecordSessionsMethod) == null) {
          LibraryServiceGrpc.getRecordSessionsMethod = getRecordSessionsMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.RecordSessionsRequest, library.v1.Library.RecordSessionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RecordSessions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RecordSessionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RecordSessionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("RecordSessions"))
              .build();
        }
      }
    }
    return getRecordSessionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.GetStatsRequest,
      library.v1.Library.GetStatsResponse> getGetStatsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetStats",
      requestType = library.v1.Library.GetStatsRequest.class,
      responseType = library.v1.Library.GetStatsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.GetStatsRequest,
      library.v1.Library.GetStatsResponse> getGetStatsMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.GetStatsRequest, library.v1.Library.GetStatsResponse> getGetStatsMethod;
    if ((getGetStatsMethod = LibraryServiceGrpc.getGetStatsMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getGetStatsMethod = LibraryServiceGrpc.getGetStatsMethod) == null) {
          LibraryServiceGrpc.getGetStatsMethod = getGetStatsMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.GetStatsRequest, library.v1.Library.GetStatsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetStats"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetStatsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetStatsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("GetStats"))
              .build();
        }
      }
    }
    return getGetStatsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.ListBookStatsRequest,
      library.v1.Library.ListBookStatsResponse> getListBookStatsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListBookStats",
      requestType = library.v1.Library.ListBookStatsRequest.class,
      responseType = library.v1.Library.ListBookStatsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.ListBookStatsRequest,
      library.v1.Library.ListBookStatsResponse> getListBookStatsMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.ListBookStatsRequest, library.v1.Library.ListBookStatsResponse> getListBookStatsMethod;
    if ((getListBookStatsMethod = LibraryServiceGrpc.getListBookStatsMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getListBookStatsMethod = LibraryServiceGrpc.getListBookStatsMethod) == null) {
          LibraryServiceGrpc.getListBookStatsMethod = getListBookStatsMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.ListBookStatsRequest, library.v1.Library.ListBookStatsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListBookStats"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ListBookStatsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ListBookStatsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("ListBookStats"))
              .build();
        }
      }
    }
    return getListBookStatsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.ResetBookStatsRequest,
      library.v1.Library.ResetBookStatsResponse> getResetBookStatsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResetBookStats",
      requestType = library.v1.Library.ResetBookStatsRequest.class,
      responseType = library.v1.Library.ResetBookStatsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.ResetBookStatsRequest,
      library.v1.Library.ResetBookStatsResponse> getResetBookStatsMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.ResetBookStatsRequest, library.v1.Library.ResetBookStatsResponse> getResetBookStatsMethod;
    if ((getResetBookStatsMethod = LibraryServiceGrpc.getResetBookStatsMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getResetBookStatsMethod = LibraryServiceGrpc.getResetBookStatsMethod) == null) {
          LibraryServiceGrpc.getResetBookStatsMethod = getResetBookStatsMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.ResetBookStatsRequest, library.v1.Library.ResetBookStatsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResetBookStats"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ResetBookStatsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ResetBookStatsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("ResetBookStats"))
              .build();
        }
      }
    }
    return getResetBookStatsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.GetMyStorageRequest,
      library.v1.Library.GetMyStorageResponse> getGetMyStorageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMyStorage",
      requestType = library.v1.Library.GetMyStorageRequest.class,
      responseType = library.v1.Library.GetMyStorageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.GetMyStorageRequest,
      library.v1.Library.GetMyStorageResponse> getGetMyStorageMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.GetMyStorageRequest, library.v1.Library.GetMyStorageResponse> getGetMyStorageMethod;
    if ((getGetMyStorageMethod = LibraryServiceGrpc.getGetMyStorageMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getGetMyStorageMethod = LibraryServiceGrpc.getGetMyStorageMethod) == null) {
          LibraryServiceGrpc.getGetMyStorageMethod = getGetMyStorageMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.GetMyStorageRequest, library.v1.Library.GetMyStorageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMyStorage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetMyStorageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetMyStorageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("GetMyStorage"))
              .build();
        }
      }
    }
    return getGetMyStorageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.ShareBookRequest,
      library.v1.Library.ShareBookResponse> getShareBookMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ShareBook",
      requestType = library.v1.Library.ShareBookRequest.class,
      responseType = library.v1.Library.ShareBookResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.ShareBookRequest,
      library.v1.Library.ShareBookResponse> getShareBookMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.ShareBookRequest, library.v1.Library.ShareBookResponse> getShareBookMethod;
    if ((getShareBookMethod = LibraryServiceGrpc.getShareBookMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getShareBookMethod = LibraryServiceGrpc.getShareBookMethod) == null) {
          LibraryServiceGrpc.getShareBookMethod = getShareBookMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.ShareBookRequest, library.v1.Library.ShareBookResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ShareBook"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ShareBookRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ShareBookResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("ShareBook"))
              .build();
        }
      }
    }
    return getShareBookMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.ListSharesRequest,
      library.v1.Library.ListSharesResponse> getListSharesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListShares",
      requestType = library.v1.Library.ListSharesRequest.class,
      responseType = library.v1.Library.ListSharesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.ListSharesRequest,
      library.v1.Library.ListSharesResponse> getListSharesMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.ListSharesRequest, library.v1.Library.ListSharesResponse> getListSharesMethod;
    if ((getListSharesMethod = LibraryServiceGrpc.getListSharesMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getListSharesMethod = LibraryServiceGrpc.getListSharesMethod) == null) {
          LibraryServiceGrpc.getListSharesMethod = getListSharesMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.ListSharesRequest, library.v1.Library.ListSharesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListShares"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ListSharesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ListSharesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("ListShares"))
              .build();
        }
      }
    }
    return getListSharesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.RespondShareRequest,
      library.v1.Library.RespondShareResponse> getRespondShareMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RespondShare",
      requestType = library.v1.Library.RespondShareRequest.class,
      responseType = library.v1.Library.RespondShareResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.RespondShareRequest,
      library.v1.Library.RespondShareResponse> getRespondShareMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.RespondShareRequest, library.v1.Library.RespondShareResponse> getRespondShareMethod;
    if ((getRespondShareMethod = LibraryServiceGrpc.getRespondShareMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getRespondShareMethod = LibraryServiceGrpc.getRespondShareMethod) == null) {
          LibraryServiceGrpc.getRespondShareMethod = getRespondShareMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.RespondShareRequest, library.v1.Library.RespondShareResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RespondShare"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RespondShareRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RespondShareResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("RespondShare"))
              .build();
        }
      }
    }
    return getRespondShareMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.RevokeShareRequest,
      library.v1.Library.RevokeShareResponse> getRevokeShareMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RevokeShare",
      requestType = library.v1.Library.RevokeShareRequest.class,
      responseType = library.v1.Library.RevokeShareResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.RevokeShareRequest,
      library.v1.Library.RevokeShareResponse> getRevokeShareMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.RevokeShareRequest, library.v1.Library.RevokeShareResponse> getRevokeShareMethod;
    if ((getRevokeShareMethod = LibraryServiceGrpc.getRevokeShareMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getRevokeShareMethod = LibraryServiceGrpc.getRevokeShareMethod) == null) {
          LibraryServiceGrpc.getRevokeShareMethod = getRevokeShareMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.RevokeShareRequest, library.v1.Library.RevokeShareResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RevokeShare"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RevokeShareRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RevokeShareResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("RevokeShare"))
              .build();
        }
      }
    }
    return getRevokeShareMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.CreateInviteRequest,
      library.v1.Library.CreateInviteResponse> getCreateInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateInvite",
      requestType = library.v1.Library.CreateInviteRequest.class,
      responseType = library.v1.Library.CreateInviteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.CreateInviteRequest,
      library.v1.Library.CreateInviteResponse> getCreateInviteMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.CreateInviteRequest, library.v1.Library.CreateInviteResponse> getCreateInviteMethod;
    if ((getCreateInviteMethod = LibraryServiceGrpc.getCreateInviteMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getCreateInviteMethod = LibraryServiceGrpc.getCreateInviteMethod) == null) {
          LibraryServiceGrpc.getCreateInviteMethod = getCreateInviteMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.CreateInviteRequest, library.v1.Library.CreateInviteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateInvite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.CreateInviteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.CreateInviteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("CreateInvite"))
              .build();
        }
      }
    }
    return getCreateInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.ListInvitesRequest,
      library.v1.Library.ListInvitesResponse> getListInvitesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListInvites",
      requestType = library.v1.Library.ListInvitesRequest.class,
      responseType = library.v1.Library.ListInvitesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.ListInvitesRequest,
      library.v1.Library.ListInvitesResponse> getListInvitesMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.ListInvitesRequest, library.v1.Library.ListInvitesResponse> getListInvitesMethod;
    if ((getListInvitesMethod = LibraryServiceGrpc.getListInvitesMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getListInvitesMethod = LibraryServiceGrpc.getListInvitesMethod) == null) {
          LibraryServiceGrpc.getListInvitesMethod = getListInvitesMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.ListInvitesRequest, library.v1.Library.ListInvitesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListInvites"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ListInvitesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.ListInvitesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("ListInvites"))
              .build();
        }
      }
    }
    return getListInvitesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.RevokeInviteRequest,
      library.v1.Library.RevokeInviteResponse> getRevokeInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RevokeInvite",
      requestType = library.v1.Library.RevokeInviteRequest.class,
      responseType = library.v1.Library.RevokeInviteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.RevokeInviteRequest,
      library.v1.Library.RevokeInviteResponse> getRevokeInviteMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.RevokeInviteRequest, library.v1.Library.RevokeInviteResponse> getRevokeInviteMethod;
    if ((getRevokeInviteMethod = LibraryServiceGrpc.getRevokeInviteMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getRevokeInviteMethod = LibraryServiceGrpc.getRevokeInviteMethod) == null) {
          LibraryServiceGrpc.getRevokeInviteMethod = getRevokeInviteMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.RevokeInviteRequest, library.v1.Library.RevokeInviteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RevokeInvite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RevokeInviteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RevokeInviteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("RevokeInvite"))
              .build();
        }
      }
    }
    return getRevokeInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.PreviewInviteRequest,
      library.v1.Library.PreviewInviteResponse> getPreviewInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PreviewInvite",
      requestType = library.v1.Library.PreviewInviteRequest.class,
      responseType = library.v1.Library.PreviewInviteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.PreviewInviteRequest,
      library.v1.Library.PreviewInviteResponse> getPreviewInviteMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.PreviewInviteRequest, library.v1.Library.PreviewInviteResponse> getPreviewInviteMethod;
    if ((getPreviewInviteMethod = LibraryServiceGrpc.getPreviewInviteMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getPreviewInviteMethod = LibraryServiceGrpc.getPreviewInviteMethod) == null) {
          LibraryServiceGrpc.getPreviewInviteMethod = getPreviewInviteMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.PreviewInviteRequest, library.v1.Library.PreviewInviteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PreviewInvite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.PreviewInviteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.PreviewInviteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("PreviewInvite"))
              .build();
        }
      }
    }
    return getPreviewInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.RedeemInviteRequest,
      library.v1.Library.RedeemInviteResponse> getRedeemInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RedeemInvite",
      requestType = library.v1.Library.RedeemInviteRequest.class,
      responseType = library.v1.Library.RedeemInviteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.RedeemInviteRequest,
      library.v1.Library.RedeemInviteResponse> getRedeemInviteMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.RedeemInviteRequest, library.v1.Library.RedeemInviteResponse> getRedeemInviteMethod;
    if ((getRedeemInviteMethod = LibraryServiceGrpc.getRedeemInviteMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getRedeemInviteMethod = LibraryServiceGrpc.getRedeemInviteMethod) == null) {
          LibraryServiceGrpc.getRedeemInviteMethod = getRedeemInviteMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.RedeemInviteRequest, library.v1.Library.RedeemInviteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RedeemInvite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RedeemInviteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RedeemInviteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("RedeemInvite"))
              .build();
        }
      }
    }
    return getRedeemInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.GetSettingsRequest,
      library.v1.Library.GetSettingsResponse> getGetSettingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSettings",
      requestType = library.v1.Library.GetSettingsRequest.class,
      responseType = library.v1.Library.GetSettingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.GetSettingsRequest,
      library.v1.Library.GetSettingsResponse> getGetSettingsMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.GetSettingsRequest, library.v1.Library.GetSettingsResponse> getGetSettingsMethod;
    if ((getGetSettingsMethod = LibraryServiceGrpc.getGetSettingsMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getGetSettingsMethod = LibraryServiceGrpc.getGetSettingsMethod) == null) {
          LibraryServiceGrpc.getGetSettingsMethod = getGetSettingsMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.GetSettingsRequest, library.v1.Library.GetSettingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSettings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetSettingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetSettingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("GetSettings"))
              .build();
        }
      }
    }
    return getGetSettingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.UpdateSettingsRequest,
      library.v1.Library.UpdateSettingsResponse> getUpdateSettingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateSettings",
      requestType = library.v1.Library.UpdateSettingsRequest.class,
      responseType = library.v1.Library.UpdateSettingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.UpdateSettingsRequest,
      library.v1.Library.UpdateSettingsResponse> getUpdateSettingsMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.UpdateSettingsRequest, library.v1.Library.UpdateSettingsResponse> getUpdateSettingsMethod;
    if ((getUpdateSettingsMethod = LibraryServiceGrpc.getUpdateSettingsMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getUpdateSettingsMethod = LibraryServiceGrpc.getUpdateSettingsMethod) == null) {
          LibraryServiceGrpc.getUpdateSettingsMethod = getUpdateSettingsMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.UpdateSettingsRequest, library.v1.Library.UpdateSettingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateSettings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.UpdateSettingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.UpdateSettingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("UpdateSettings"))
              .build();
        }
      }
    }
    return getUpdateSettingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.GetUserQuotaRequest,
      library.v1.Library.GetUserQuotaResponse> getGetUserQuotaMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetUserQuota",
      requestType = library.v1.Library.GetUserQuotaRequest.class,
      responseType = library.v1.Library.GetUserQuotaResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.GetUserQuotaRequest,
      library.v1.Library.GetUserQuotaResponse> getGetUserQuotaMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.GetUserQuotaRequest, library.v1.Library.GetUserQuotaResponse> getGetUserQuotaMethod;
    if ((getGetUserQuotaMethod = LibraryServiceGrpc.getGetUserQuotaMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getGetUserQuotaMethod = LibraryServiceGrpc.getGetUserQuotaMethod) == null) {
          LibraryServiceGrpc.getGetUserQuotaMethod = getGetUserQuotaMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.GetUserQuotaRequest, library.v1.Library.GetUserQuotaResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetUserQuota"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetUserQuotaRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.GetUserQuotaResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("GetUserQuota"))
              .build();
        }
      }
    }
    return getGetUserQuotaMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.SetUserQuotaRequest,
      library.v1.Library.SetUserQuotaResponse> getSetUserQuotaMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetUserQuota",
      requestType = library.v1.Library.SetUserQuotaRequest.class,
      responseType = library.v1.Library.SetUserQuotaResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.SetUserQuotaRequest,
      library.v1.Library.SetUserQuotaResponse> getSetUserQuotaMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.SetUserQuotaRequest, library.v1.Library.SetUserQuotaResponse> getSetUserQuotaMethod;
    if ((getSetUserQuotaMethod = LibraryServiceGrpc.getSetUserQuotaMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getSetUserQuotaMethod = LibraryServiceGrpc.getSetUserQuotaMethod) == null) {
          LibraryServiceGrpc.getSetUserQuotaMethod = getSetUserQuotaMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.SetUserQuotaRequest, library.v1.Library.SetUserQuotaResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetUserQuota"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.SetUserQuotaRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.SetUserQuotaResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("SetUserQuota"))
              .build();
        }
      }
    }
    return getSetUserQuotaMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.RecalculateUsageRequest,
      library.v1.Library.RecalculateUsageResponse> getRecalculateUsageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RecalculateUsage",
      requestType = library.v1.Library.RecalculateUsageRequest.class,
      responseType = library.v1.Library.RecalculateUsageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.RecalculateUsageRequest,
      library.v1.Library.RecalculateUsageResponse> getRecalculateUsageMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.RecalculateUsageRequest, library.v1.Library.RecalculateUsageResponse> getRecalculateUsageMethod;
    if ((getRecalculateUsageMethod = LibraryServiceGrpc.getRecalculateUsageMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getRecalculateUsageMethod = LibraryServiceGrpc.getRecalculateUsageMethod) == null) {
          LibraryServiceGrpc.getRecalculateUsageMethod = getRecalculateUsageMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.RecalculateUsageRequest, library.v1.Library.RecalculateUsageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RecalculateUsage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RecalculateUsageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.RecalculateUsageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("RecalculateUsage"))
              .build();
        }
      }
    }
    return getRecalculateUsageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<library.v1.Library.CleanSystemFundRequest,
      library.v1.Library.CleanSystemFundResponse> getCleanSystemFundMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CleanSystemFund",
      requestType = library.v1.Library.CleanSystemFundRequest.class,
      responseType = library.v1.Library.CleanSystemFundResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<library.v1.Library.CleanSystemFundRequest,
      library.v1.Library.CleanSystemFundResponse> getCleanSystemFundMethod() {
    io.grpc.MethodDescriptor<library.v1.Library.CleanSystemFundRequest, library.v1.Library.CleanSystemFundResponse> getCleanSystemFundMethod;
    if ((getCleanSystemFundMethod = LibraryServiceGrpc.getCleanSystemFundMethod) == null) {
      synchronized (LibraryServiceGrpc.class) {
        if ((getCleanSystemFundMethod = LibraryServiceGrpc.getCleanSystemFundMethod) == null) {
          LibraryServiceGrpc.getCleanSystemFundMethod = getCleanSystemFundMethod =
              io.grpc.MethodDescriptor.<library.v1.Library.CleanSystemFundRequest, library.v1.Library.CleanSystemFundResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CleanSystemFund"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.CleanSystemFundRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  library.v1.Library.CleanSystemFundResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LibraryServiceMethodDescriptorSupplier("CleanSystemFund"))
              .build();
        }
      }
    }
    return getCleanSystemFundMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static LibraryServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LibraryServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LibraryServiceStub>() {
        @java.lang.Override
        public LibraryServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LibraryServiceStub(channel, callOptions);
        }
      };
    return LibraryServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static LibraryServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LibraryServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LibraryServiceBlockingStub>() {
        @java.lang.Override
        public LibraryServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LibraryServiceBlockingStub(channel, callOptions);
        }
      };
    return LibraryServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static LibraryServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LibraryServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LibraryServiceFutureStub>() {
        @java.lang.Override
        public LibraryServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LibraryServiceFutureStub(channel, callOptions);
        }
      };
    return LibraryServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * LibraryService keeps the ebooks (EPUB, PDF and MOBI/AZW3 without DRM) of the users, what they read of them (position, highlights, notes, time) and who
   * they share them with. A file is stored once, by the sha256 of its content (the blob); a user holds a book (an entry of the
   * own library) that points at a blob, so a second upload or a share costs no disk. The owner of the storage quota is the user who
   * uploaded the blob first (the payer). The reading state belongs to the user and the blob, not to the entry, so it survives a
   * revoked share and an entry saved later.
   * Codes are lowercase strings:
   *   format: epub | pdf | mobi (a Kindle book without DRM: .mobi or .azw3)          origin: uploaded | shared          state: active | revoked
   *   annotation kind: highlight | note | bookmark
   *   share status: pending | accepted | declined | revoked
   * A locator is JSON: {"type":"epub-cfi","cfi":"epubcfi(...)"} or {"type":"pdf","page":N,"rects":[[x,y,w,h]...]} with the
   * rectangles normalised 0..1 on the page. Errors carry a stable `reason` (see reasons.json of the service) and params.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * UploadBook receives an ebook (the first message has the file name and the shelf options, every message may carry a part of
     * the file in `data`), checks it, stores it once by content and adds it to the library of the caller. workspace_id is only
     * used to put the book on the shelf of that family (share_with_workspace). Fails with INVALID_ARGUMENT (book_unsupported,
     * book_too_large, book_empty), RESOURCE_EXHAUSTED (storage_quota_exceeded). Permission: library:book:write.
     * </pre>
     */
    default io.grpc.stub.StreamObserver<library.v1.Library.UploadBookRequest> uploadBook(
        io.grpc.stub.StreamObserver<library.v1.Library.UploadBookResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getUploadBookMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListShelf lists the shelf of a workspace, newest first, a page at a time (page_size, page_token, next_page_token) and
     * optionally only the books that match a query: for the personal workspace the books of the caller (own and shared with them),
     * for a family the books its members put on the shelf. INVALID_ARGUMENT invalid_page_token for a token this list did not give. Permission: library:book:read.
     * </pre>
     */
    default void listShelf(library.v1.Library.ListShelfRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ListShelfResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListShelfMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetBook returns one entry of the library of the caller. Permission: library:book:read.
     * </pre>
     */
    default void getBook(library.v1.Library.GetBookRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetBookResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetBookMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateBook changes the title, author or language of an entry (the metadata is the caller's own). Permission: library:book:write.
     * </pre>
     */
    default void updateBook(library.v1.Library.UpdateBookRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.UpdateBookResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateBookMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetBookCover receives an image (client stream: the first message has book_id, every message may carry a part of the image in
     * `data`) and makes it the cover of an entry of the caller, in place of the one of the file; nobody else who holds the file sees
     * it. At most 2 MiB, JPEG, PNG, GIF or WebP; it takes that much of the caller's quota. Fails with INVALID_ARGUMENT (cover_invalid,
     * cover_too_large), RESOURCE_EXHAUSTED (storage_quota_exceeded). Permission: library:book:write.
     * </pre>
     */
    default io.grpc.stub.StreamObserver<library.v1.Library.SetBookCoverRequest> setBookCover(
        io.grpc.stub.StreamObserver<library.v1.Library.SetBookCoverResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getSetBookCoverMethod(), responseObserver);
    }

    /**
     * <pre>
     * RemoveBookCover takes the chosen cover of an entry away (the entry shows the cover of the file again) and gives its bytes back
     * to the quota. Not an error when there is none. Permission: library:book:write.
     * </pre>
     */
    default void removeBookCover(library.v1.Library.RemoveBookCoverRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RemoveBookCoverResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRemoveBookCoverMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetBookFavorite marks an entry of the caller as a favourite, or takes the mark away. It is the caller's own mark: it changes nothing
     * for others who hold the file and does not change the version of the entry. Permission: library:book:write.
     * </pre>
     */
    default void setBookFavorite(library.v1.Library.SetBookFavoriteRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.SetBookFavoriteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetBookFavoriteMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteBook removes an entry of the library of the caller. The file goes when nobody holds it any more; the storage the caller
     * paid for is handed over to another holder or to the system. Permission: library:book:write.
     * </pre>
     */
    default void deleteBook(library.v1.Library.DeleteBookRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.DeleteBookResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteBookMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateFileUrl makes a signed URL (valid 10 minutes) of the file, for the HTTP plane that serves it with Range. The entry has
     * to be active and the caller's, or (workspace_id) on the shelf of a family the caller belongs to. Permission: library:book:read.
     * </pre>
     */
    default void createFileUrl(library.v1.Library.CreateFileUrlRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.CreateFileUrlResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateFileUrlMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetBookForKnowledge is for the knowledge service (the service token, role knowledge_client; no user is signed in): the facts
     * of an active book of the user, owned by them, and a signed URL of its file (valid 10 minutes) so the service reads the text
     * to index it. A book that is not the user's, or that is gone, is NOT_FOUND. Permission: library:knowledge:read.
     * </pre>
     */
    default void getBookForKnowledge(library.v1.Library.GetBookForKnowledgeRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetBookForKnowledgeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetBookForKnowledgeMethod(), responseObserver);
    }

    /**
     * <pre>
     * ShareToWorkspace puts a book of the caller on the shelf of a family they belong to. Permission: library:book:write.
     * </pre>
     */
    default void shareToWorkspace(library.v1.Library.ShareToWorkspaceRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ShareToWorkspaceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getShareToWorkspaceMethod(), responseObserver);
    }

    /**
     * <pre>
     * UnshareFromWorkspace takes a book off the shelf of a family: the one who put it there or an owner/admin of the family.
     * Permission: library:book:write.
     * </pre>
     */
    default void unshareFromWorkspace(library.v1.Library.UnshareFromWorkspaceRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.UnshareFromWorkspaceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnshareFromWorkspaceMethod(), responseObserver);
    }

    /**
     * <pre>
     * SaveToMyLibrary keeps a book of a family shelf in the own library (an entry of origin shared; no disk, no quota).
     * Permission: library:book:write.
     * </pre>
     */
    default void saveToMyLibrary(library.v1.Library.SaveToMyLibraryRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.SaveToMyLibraryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveToMyLibraryMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetPosition returns where the caller stopped reading a book (NOT_FOUND-free: an empty answer when there is none).
     * Permission: library:book:read.
     * </pre>
     */
    default void getPosition(library.v1.Library.GetPositionRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetPositionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPositionMethod(), responseObserver);
    }

    /**
     * <pre>
     * PutPosition saves the position when it is newer (by read_at) than the stored one; the answer is the position that stands.
     * Permission: library:book:write.
     * </pre>
     */
    default void putPosition(library.v1.Library.PutPositionRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.PutPositionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPutPositionMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListPositions returns the positions of every book of the caller (for the first sync of a device). Permission: library:book:read.
     * </pre>
     */
    default void listPositions(library.v1.Library.ListPositionsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ListPositionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPositionsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListAnnotations returns the highlights, notes and bookmarks of the caller changed after a cursor (seq), tombstones
     * included, so a device can pull what the others wrote. Permission: library:book:read.
     * </pre>
     */
    default void listAnnotations(library.v1.Library.ListAnnotationsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ListAnnotationsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListAnnotationsMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpsertAnnotations writes a batch of annotations; ids come from the client, so a retry changes nothing; the later updated_at
     * wins. Permission: library:book:write.
     * </pre>
     */
    default void upsertAnnotations(library.v1.Library.UpsertAnnotationsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.UpsertAnnotationsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpsertAnnotationsMethod(), responseObserver);
    }

    /**
     * <pre>
     * RecordSessions writes a batch of reading sessions; ids come from the client, so a retry changes nothing. Permission: library:book:write.
     * </pre>
     */
    default void recordSessions(library.v1.Library.RecordSessionsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RecordSessionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRecordSessionsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetStats returns the reading time per day, the books finished and the streak, by days of the time zone of the caller.
     * Permission: library:book:read.
     * </pre>
     */
    default void getStats(library.v1.Library.GetStatsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetStatsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetStatsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListBookStats lists the time the caller read each book (and how far they are), the most read first, a page at a time; or, with
     * content_ids, just those books. Permission: library:book:read.
     * </pre>
     */
    default void listBookStats(library.v1.Library.ListBookStatsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ListBookStatsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListBookStatsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ResetBookStats deletes the reading time the caller recorded for one book (by content id). When the caller no longer holds the
     * book, the reading position goes too (nothing is left to resume). A book still in the library keeps its position.
     * Permission: library:book:write.
     * </pre>
     */
    default void resetBookStats(library.v1.Library.ResetBookStatsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ResetBookStatsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResetBookStatsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetMyStorage returns what the caller's uploads take and the limit in effect. Permission: library:book:read.
     * </pre>
     */
    default void getMyStorage(library.v1.Library.GetMyStorageRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetMyStorageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMyStorageMethod(), responseObserver);
    }

    /**
     * <pre>
     * ShareBook invites a person, by e-mail, to read a book of the caller. The e-mail is not looked up: the invitation waits for
     * whoever opens the library with that verified address. Permission: library:book:write.
     * </pre>
     */
    default void shareBook(library.v1.Library.ShareBookRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ShareBookResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getShareBookMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListShares lists the invitations the caller received (incoming) or made (outgoing). Permission: library:book:read.
     * </pre>
     */
    default void listShares(library.v1.Library.ListSharesRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ListSharesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListSharesMethod(), responseObserver);
    }

    /**
     * <pre>
     * RespondShare accepts or declines an invitation; every failure is NOT_FOUND share_not_found. Permission: library:book:write.
     * </pre>
     */
    default void respondShare(library.v1.Library.RespondShareRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RespondShareResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRespondShareMethod(), responseObserver);
    }

    /**
     * <pre>
     * RevokeShare takes a share back: the entry of the recipient turns revoked (the notes stay, the file goes).
     * Permission: library:book:write.
     * </pre>
     */
    default void revokeShare(library.v1.Library.RevokeShareRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RevokeShareResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRevokeShareMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateInvite makes an invite link for a book; the token is in the answer once and is stored hashed. Permission: library:book:write.
     * </pre>
     */
    default void createInvite(library.v1.Library.CreateInviteRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.CreateInviteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateInviteMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListInvites lists the invite links of the caller. Permission: library:book:read.
     * </pre>
     */
    default void listInvites(library.v1.Library.ListInvitesRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ListInvitesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListInvitesMethod(), responseObserver);
    }

    /**
     * <pre>
     * RevokeInvite switches an invite link off. Permission: library:book:write.
     * </pre>
     */
    default void revokeInvite(library.v1.Library.RevokeInviteRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RevokeInviteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRevokeInviteMethod(), responseObserver);
    }

    /**
     * <pre>
     * PreviewInvite tells the title and who shares it, nothing more. Every failure is NOT_FOUND invite_not_found. Permission: library:book:read.
     * </pre>
     */
    default void previewInvite(library.v1.Library.PreviewInviteRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.PreviewInviteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPreviewInviteMethod(), responseObserver);
    }

    /**
     * <pre>
     * RedeemInvite adds the book to the library of the caller (origin shared). Rate limited. Permission: library:book:write.
     * </pre>
     */
    default void redeemInvite(library.v1.Library.RedeemInviteRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RedeemInviteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRedeemInviteMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetSettings returns the settings of the library. Permission: library:settings:read.
     * </pre>
     */
    default void getSettings(library.v1.Library.GetSettingsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetSettingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSettingsMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateSettings changes them. Permission: library:settings:write.
     * </pre>
     */
    default void updateSettings(library.v1.Library.UpdateSettingsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.UpdateSettingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateSettingsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetUserQuota returns what a user takes, the limit set for the user and the limit in effect. Permission: library:quota:read.
     * </pre>
     */
    default void getUserQuota(library.v1.Library.GetUserQuotaRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetUserQuotaResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetUserQuotaMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetUserQuota sets the own limit of a user (0: the default again). Permission: library:quota:write.
     * </pre>
     */
    default void setUserQuota(library.v1.Library.SetUserQuotaRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.SetUserQuotaResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetUserQuotaMethod(), responseObserver);
    }

    /**
     * <pre>
     * RecalculateUsage recomputes what a user takes from the blobs the user pays for. Permission: library:quota:write.
     * </pre>
     */
    default void recalculateUsage(library.v1.Library.RecalculateUsageRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RecalculateUsageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRecalculateUsageMethod(), responseObserver);
    }

    /**
     * <pre>
     * CleanSystemFund tidies what no user pays for: it gives the payment of a file that people still hold to the earliest holder whose
     * quota has room, and collects the files nobody holds that have waited a few minutes. It deletes no book of any user. Answers with
     * what it did and what the fund holds afterwards. Permission: library:quota:write.
     * </pre>
     */
    default void cleanSystemFund(library.v1.Library.CleanSystemFundRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.CleanSystemFundResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCleanSystemFundMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service LibraryService.
   * <pre>
   * LibraryService keeps the ebooks (EPUB, PDF and MOBI/AZW3 without DRM) of the users, what they read of them (position, highlights, notes, time) and who
   * they share them with. A file is stored once, by the sha256 of its content (the blob); a user holds a book (an entry of the
   * own library) that points at a blob, so a second upload or a share costs no disk. The owner of the storage quota is the user who
   * uploaded the blob first (the payer). The reading state belongs to the user and the blob, not to the entry, so it survives a
   * revoked share and an entry saved later.
   * Codes are lowercase strings:
   *   format: epub | pdf | mobi (a Kindle book without DRM: .mobi or .azw3)          origin: uploaded | shared          state: active | revoked
   *   annotation kind: highlight | note | bookmark
   *   share status: pending | accepted | declined | revoked
   * A locator is JSON: {"type":"epub-cfi","cfi":"epubcfi(...)"} or {"type":"pdf","page":N,"rects":[[x,y,w,h]...]} with the
   * rectangles normalised 0..1 on the page. Errors carry a stable `reason` (see reasons.json of the service) and params.
   * </pre>
   */
  public static abstract class LibraryServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return LibraryServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service LibraryService.
   * <pre>
   * LibraryService keeps the ebooks (EPUB, PDF and MOBI/AZW3 without DRM) of the users, what they read of them (position, highlights, notes, time) and who
   * they share them with. A file is stored once, by the sha256 of its content (the blob); a user holds a book (an entry of the
   * own library) that points at a blob, so a second upload or a share costs no disk. The owner of the storage quota is the user who
   * uploaded the blob first (the payer). The reading state belongs to the user and the blob, not to the entry, so it survives a
   * revoked share and an entry saved later.
   * Codes are lowercase strings:
   *   format: epub | pdf | mobi (a Kindle book without DRM: .mobi or .azw3)          origin: uploaded | shared          state: active | revoked
   *   annotation kind: highlight | note | bookmark
   *   share status: pending | accepted | declined | revoked
   * A locator is JSON: {"type":"epub-cfi","cfi":"epubcfi(...)"} or {"type":"pdf","page":N,"rects":[[x,y,w,h]...]} with the
   * rectangles normalised 0..1 on the page. Errors carry a stable `reason` (see reasons.json of the service) and params.
   * </pre>
   */
  public static final class LibraryServiceStub
      extends io.grpc.stub.AbstractAsyncStub<LibraryServiceStub> {
    private LibraryServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LibraryServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LibraryServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * UploadBook receives an ebook (the first message has the file name and the shelf options, every message may carry a part of
     * the file in `data`), checks it, stores it once by content and adds it to the library of the caller. workspace_id is only
     * used to put the book on the shelf of that family (share_with_workspace). Fails with INVALID_ARGUMENT (book_unsupported,
     * book_too_large, book_empty), RESOURCE_EXHAUSTED (storage_quota_exceeded). Permission: library:book:write.
     * </pre>
     */
    public io.grpc.stub.StreamObserver<library.v1.Library.UploadBookRequest> uploadBook(
        io.grpc.stub.StreamObserver<library.v1.Library.UploadBookResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getUploadBookMethod(), getCallOptions()), responseObserver);
    }

    /**
     * <pre>
     * ListShelf lists the shelf of a workspace, newest first, a page at a time (page_size, page_token, next_page_token) and
     * optionally only the books that match a query: for the personal workspace the books of the caller (own and shared with them),
     * for a family the books its members put on the shelf. INVALID_ARGUMENT invalid_page_token for a token this list did not give. Permission: library:book:read.
     * </pre>
     */
    public void listShelf(library.v1.Library.ListShelfRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ListShelfResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListShelfMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetBook returns one entry of the library of the caller. Permission: library:book:read.
     * </pre>
     */
    public void getBook(library.v1.Library.GetBookRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetBookResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetBookMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateBook changes the title, author or language of an entry (the metadata is the caller's own). Permission: library:book:write.
     * </pre>
     */
    public void updateBook(library.v1.Library.UpdateBookRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.UpdateBookResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateBookMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetBookCover receives an image (client stream: the first message has book_id, every message may carry a part of the image in
     * `data`) and makes it the cover of an entry of the caller, in place of the one of the file; nobody else who holds the file sees
     * it. At most 2 MiB, JPEG, PNG, GIF or WebP; it takes that much of the caller's quota. Fails with INVALID_ARGUMENT (cover_invalid,
     * cover_too_large), RESOURCE_EXHAUSTED (storage_quota_exceeded). Permission: library:book:write.
     * </pre>
     */
    public io.grpc.stub.StreamObserver<library.v1.Library.SetBookCoverRequest> setBookCover(
        io.grpc.stub.StreamObserver<library.v1.Library.SetBookCoverResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getSetBookCoverMethod(), getCallOptions()), responseObserver);
    }

    /**
     * <pre>
     * RemoveBookCover takes the chosen cover of an entry away (the entry shows the cover of the file again) and gives its bytes back
     * to the quota. Not an error when there is none. Permission: library:book:write.
     * </pre>
     */
    public void removeBookCover(library.v1.Library.RemoveBookCoverRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RemoveBookCoverResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRemoveBookCoverMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetBookFavorite marks an entry of the caller as a favourite, or takes the mark away. It is the caller's own mark: it changes nothing
     * for others who hold the file and does not change the version of the entry. Permission: library:book:write.
     * </pre>
     */
    public void setBookFavorite(library.v1.Library.SetBookFavoriteRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.SetBookFavoriteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetBookFavoriteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteBook removes an entry of the library of the caller. The file goes when nobody holds it any more; the storage the caller
     * paid for is handed over to another holder or to the system. Permission: library:book:write.
     * </pre>
     */
    public void deleteBook(library.v1.Library.DeleteBookRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.DeleteBookResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteBookMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateFileUrl makes a signed URL (valid 10 minutes) of the file, for the HTTP plane that serves it with Range. The entry has
     * to be active and the caller's, or (workspace_id) on the shelf of a family the caller belongs to. Permission: library:book:read.
     * </pre>
     */
    public void createFileUrl(library.v1.Library.CreateFileUrlRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.CreateFileUrlResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateFileUrlMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetBookForKnowledge is for the knowledge service (the service token, role knowledge_client; no user is signed in): the facts
     * of an active book of the user, owned by them, and a signed URL of its file (valid 10 minutes) so the service reads the text
     * to index it. A book that is not the user's, or that is gone, is NOT_FOUND. Permission: library:knowledge:read.
     * </pre>
     */
    public void getBookForKnowledge(library.v1.Library.GetBookForKnowledgeRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetBookForKnowledgeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetBookForKnowledgeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ShareToWorkspace puts a book of the caller on the shelf of a family they belong to. Permission: library:book:write.
     * </pre>
     */
    public void shareToWorkspace(library.v1.Library.ShareToWorkspaceRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ShareToWorkspaceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getShareToWorkspaceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UnshareFromWorkspace takes a book off the shelf of a family: the one who put it there or an owner/admin of the family.
     * Permission: library:book:write.
     * </pre>
     */
    public void unshareFromWorkspace(library.v1.Library.UnshareFromWorkspaceRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.UnshareFromWorkspaceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUnshareFromWorkspaceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SaveToMyLibrary keeps a book of a family shelf in the own library (an entry of origin shared; no disk, no quota).
     * Permission: library:book:write.
     * </pre>
     */
    public void saveToMyLibrary(library.v1.Library.SaveToMyLibraryRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.SaveToMyLibraryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveToMyLibraryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetPosition returns where the caller stopped reading a book (NOT_FOUND-free: an empty answer when there is none).
     * Permission: library:book:read.
     * </pre>
     */
    public void getPosition(library.v1.Library.GetPositionRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetPositionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPositionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PutPosition saves the position when it is newer (by read_at) than the stored one; the answer is the position that stands.
     * Permission: library:book:write.
     * </pre>
     */
    public void putPosition(library.v1.Library.PutPositionRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.PutPositionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPutPositionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListPositions returns the positions of every book of the caller (for the first sync of a device). Permission: library:book:read.
     * </pre>
     */
    public void listPositions(library.v1.Library.ListPositionsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ListPositionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPositionsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListAnnotations returns the highlights, notes and bookmarks of the caller changed after a cursor (seq), tombstones
     * included, so a device can pull what the others wrote. Permission: library:book:read.
     * </pre>
     */
    public void listAnnotations(library.v1.Library.ListAnnotationsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ListAnnotationsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListAnnotationsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpsertAnnotations writes a batch of annotations; ids come from the client, so a retry changes nothing; the later updated_at
     * wins. Permission: library:book:write.
     * </pre>
     */
    public void upsertAnnotations(library.v1.Library.UpsertAnnotationsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.UpsertAnnotationsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpsertAnnotationsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RecordSessions writes a batch of reading sessions; ids come from the client, so a retry changes nothing. Permission: library:book:write.
     * </pre>
     */
    public void recordSessions(library.v1.Library.RecordSessionsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RecordSessionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRecordSessionsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetStats returns the reading time per day, the books finished and the streak, by days of the time zone of the caller.
     * Permission: library:book:read.
     * </pre>
     */
    public void getStats(library.v1.Library.GetStatsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetStatsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetStatsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListBookStats lists the time the caller read each book (and how far they are), the most read first, a page at a time; or, with
     * content_ids, just those books. Permission: library:book:read.
     * </pre>
     */
    public void listBookStats(library.v1.Library.ListBookStatsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ListBookStatsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListBookStatsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ResetBookStats deletes the reading time the caller recorded for one book (by content id). When the caller no longer holds the
     * book, the reading position goes too (nothing is left to resume). A book still in the library keeps its position.
     * Permission: library:book:write.
     * </pre>
     */
    public void resetBookStats(library.v1.Library.ResetBookStatsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ResetBookStatsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResetBookStatsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetMyStorage returns what the caller's uploads take and the limit in effect. Permission: library:book:read.
     * </pre>
     */
    public void getMyStorage(library.v1.Library.GetMyStorageRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetMyStorageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMyStorageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ShareBook invites a person, by e-mail, to read a book of the caller. The e-mail is not looked up: the invitation waits for
     * whoever opens the library with that verified address. Permission: library:book:write.
     * </pre>
     */
    public void shareBook(library.v1.Library.ShareBookRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ShareBookResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getShareBookMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListShares lists the invitations the caller received (incoming) or made (outgoing). Permission: library:book:read.
     * </pre>
     */
    public void listShares(library.v1.Library.ListSharesRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ListSharesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListSharesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RespondShare accepts or declines an invitation; every failure is NOT_FOUND share_not_found. Permission: library:book:write.
     * </pre>
     */
    public void respondShare(library.v1.Library.RespondShareRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RespondShareResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRespondShareMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RevokeShare takes a share back: the entry of the recipient turns revoked (the notes stay, the file goes).
     * Permission: library:book:write.
     * </pre>
     */
    public void revokeShare(library.v1.Library.RevokeShareRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RevokeShareResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRevokeShareMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateInvite makes an invite link for a book; the token is in the answer once and is stored hashed. Permission: library:book:write.
     * </pre>
     */
    public void createInvite(library.v1.Library.CreateInviteRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.CreateInviteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListInvites lists the invite links of the caller. Permission: library:book:read.
     * </pre>
     */
    public void listInvites(library.v1.Library.ListInvitesRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.ListInvitesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListInvitesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RevokeInvite switches an invite link off. Permission: library:book:write.
     * </pre>
     */
    public void revokeInvite(library.v1.Library.RevokeInviteRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RevokeInviteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRevokeInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PreviewInvite tells the title and who shares it, nothing more. Every failure is NOT_FOUND invite_not_found. Permission: library:book:read.
     * </pre>
     */
    public void previewInvite(library.v1.Library.PreviewInviteRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.PreviewInviteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPreviewInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RedeemInvite adds the book to the library of the caller (origin shared). Rate limited. Permission: library:book:write.
     * </pre>
     */
    public void redeemInvite(library.v1.Library.RedeemInviteRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RedeemInviteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRedeemInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetSettings returns the settings of the library. Permission: library:settings:read.
     * </pre>
     */
    public void getSettings(library.v1.Library.GetSettingsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetSettingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSettingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateSettings changes them. Permission: library:settings:write.
     * </pre>
     */
    public void updateSettings(library.v1.Library.UpdateSettingsRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.UpdateSettingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateSettingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetUserQuota returns what a user takes, the limit set for the user and the limit in effect. Permission: library:quota:read.
     * </pre>
     */
    public void getUserQuota(library.v1.Library.GetUserQuotaRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.GetUserQuotaResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetUserQuotaMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetUserQuota sets the own limit of a user (0: the default again). Permission: library:quota:write.
     * </pre>
     */
    public void setUserQuota(library.v1.Library.SetUserQuotaRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.SetUserQuotaResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetUserQuotaMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RecalculateUsage recomputes what a user takes from the blobs the user pays for. Permission: library:quota:write.
     * </pre>
     */
    public void recalculateUsage(library.v1.Library.RecalculateUsageRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.RecalculateUsageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRecalculateUsageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CleanSystemFund tidies what no user pays for: it gives the payment of a file that people still hold to the earliest holder whose
     * quota has room, and collects the files nobody holds that have waited a few minutes. It deletes no book of any user. Answers with
     * what it did and what the fund holds afterwards. Permission: library:quota:write.
     * </pre>
     */
    public void cleanSystemFund(library.v1.Library.CleanSystemFundRequest request,
        io.grpc.stub.StreamObserver<library.v1.Library.CleanSystemFundResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCleanSystemFundMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service LibraryService.
   * <pre>
   * LibraryService keeps the ebooks (EPUB, PDF and MOBI/AZW3 without DRM) of the users, what they read of them (position, highlights, notes, time) and who
   * they share them with. A file is stored once, by the sha256 of its content (the blob); a user holds a book (an entry of the
   * own library) that points at a blob, so a second upload or a share costs no disk. The owner of the storage quota is the user who
   * uploaded the blob first (the payer). The reading state belongs to the user and the blob, not to the entry, so it survives a
   * revoked share and an entry saved later.
   * Codes are lowercase strings:
   *   format: epub | pdf | mobi (a Kindle book without DRM: .mobi or .azw3)          origin: uploaded | shared          state: active | revoked
   *   annotation kind: highlight | note | bookmark
   *   share status: pending | accepted | declined | revoked
   * A locator is JSON: {"type":"epub-cfi","cfi":"epubcfi(...)"} or {"type":"pdf","page":N,"rects":[[x,y,w,h]...]} with the
   * rectangles normalised 0..1 on the page. Errors carry a stable `reason` (see reasons.json of the service) and params.
   * </pre>
   */
  public static final class LibraryServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<LibraryServiceBlockingStub> {
    private LibraryServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LibraryServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LibraryServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListShelf lists the shelf of a workspace, newest first, a page at a time (page_size, page_token, next_page_token) and
     * optionally only the books that match a query: for the personal workspace the books of the caller (own and shared with them),
     * for a family the books its members put on the shelf. INVALID_ARGUMENT invalid_page_token for a token this list did not give. Permission: library:book:read.
     * </pre>
     */
    public library.v1.Library.ListShelfResponse listShelf(library.v1.Library.ListShelfRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListShelfMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetBook returns one entry of the library of the caller. Permission: library:book:read.
     * </pre>
     */
    public library.v1.Library.GetBookResponse getBook(library.v1.Library.GetBookRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetBookMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateBook changes the title, author or language of an entry (the metadata is the caller's own). Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.UpdateBookResponse updateBook(library.v1.Library.UpdateBookRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateBookMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RemoveBookCover takes the chosen cover of an entry away (the entry shows the cover of the file again) and gives its bytes back
     * to the quota. Not an error when there is none. Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.RemoveBookCoverResponse removeBookCover(library.v1.Library.RemoveBookCoverRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRemoveBookCoverMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetBookFavorite marks an entry of the caller as a favourite, or takes the mark away. It is the caller's own mark: it changes nothing
     * for others who hold the file and does not change the version of the entry. Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.SetBookFavoriteResponse setBookFavorite(library.v1.Library.SetBookFavoriteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetBookFavoriteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteBook removes an entry of the library of the caller. The file goes when nobody holds it any more; the storage the caller
     * paid for is handed over to another holder or to the system. Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.DeleteBookResponse deleteBook(library.v1.Library.DeleteBookRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteBookMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateFileUrl makes a signed URL (valid 10 minutes) of the file, for the HTTP plane that serves it with Range. The entry has
     * to be active and the caller's, or (workspace_id) on the shelf of a family the caller belongs to. Permission: library:book:read.
     * </pre>
     */
    public library.v1.Library.CreateFileUrlResponse createFileUrl(library.v1.Library.CreateFileUrlRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateFileUrlMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetBookForKnowledge is for the knowledge service (the service token, role knowledge_client; no user is signed in): the facts
     * of an active book of the user, owned by them, and a signed URL of its file (valid 10 minutes) so the service reads the text
     * to index it. A book that is not the user's, or that is gone, is NOT_FOUND. Permission: library:knowledge:read.
     * </pre>
     */
    public library.v1.Library.GetBookForKnowledgeResponse getBookForKnowledge(library.v1.Library.GetBookForKnowledgeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetBookForKnowledgeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ShareToWorkspace puts a book of the caller on the shelf of a family they belong to. Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.ShareToWorkspaceResponse shareToWorkspace(library.v1.Library.ShareToWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getShareToWorkspaceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UnshareFromWorkspace takes a book off the shelf of a family: the one who put it there or an owner/admin of the family.
     * Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.UnshareFromWorkspaceResponse unshareFromWorkspace(library.v1.Library.UnshareFromWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUnshareFromWorkspaceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SaveToMyLibrary keeps a book of a family shelf in the own library (an entry of origin shared; no disk, no quota).
     * Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.SaveToMyLibraryResponse saveToMyLibrary(library.v1.Library.SaveToMyLibraryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveToMyLibraryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetPosition returns where the caller stopped reading a book (NOT_FOUND-free: an empty answer when there is none).
     * Permission: library:book:read.
     * </pre>
     */
    public library.v1.Library.GetPositionResponse getPosition(library.v1.Library.GetPositionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPositionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PutPosition saves the position when it is newer (by read_at) than the stored one; the answer is the position that stands.
     * Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.PutPositionResponse putPosition(library.v1.Library.PutPositionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPutPositionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListPositions returns the positions of every book of the caller (for the first sync of a device). Permission: library:book:read.
     * </pre>
     */
    public library.v1.Library.ListPositionsResponse listPositions(library.v1.Library.ListPositionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPositionsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListAnnotations returns the highlights, notes and bookmarks of the caller changed after a cursor (seq), tombstones
     * included, so a device can pull what the others wrote. Permission: library:book:read.
     * </pre>
     */
    public library.v1.Library.ListAnnotationsResponse listAnnotations(library.v1.Library.ListAnnotationsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListAnnotationsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpsertAnnotations writes a batch of annotations; ids come from the client, so a retry changes nothing; the later updated_at
     * wins. Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.UpsertAnnotationsResponse upsertAnnotations(library.v1.Library.UpsertAnnotationsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpsertAnnotationsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RecordSessions writes a batch of reading sessions; ids come from the client, so a retry changes nothing. Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.RecordSessionsResponse recordSessions(library.v1.Library.RecordSessionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRecordSessionsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetStats returns the reading time per day, the books finished and the streak, by days of the time zone of the caller.
     * Permission: library:book:read.
     * </pre>
     */
    public library.v1.Library.GetStatsResponse getStats(library.v1.Library.GetStatsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetStatsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListBookStats lists the time the caller read each book (and how far they are), the most read first, a page at a time; or, with
     * content_ids, just those books. Permission: library:book:read.
     * </pre>
     */
    public library.v1.Library.ListBookStatsResponse listBookStats(library.v1.Library.ListBookStatsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListBookStatsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ResetBookStats deletes the reading time the caller recorded for one book (by content id). When the caller no longer holds the
     * book, the reading position goes too (nothing is left to resume). A book still in the library keeps its position.
     * Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.ResetBookStatsResponse resetBookStats(library.v1.Library.ResetBookStatsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResetBookStatsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetMyStorage returns what the caller's uploads take and the limit in effect. Permission: library:book:read.
     * </pre>
     */
    public library.v1.Library.GetMyStorageResponse getMyStorage(library.v1.Library.GetMyStorageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMyStorageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ShareBook invites a person, by e-mail, to read a book of the caller. The e-mail is not looked up: the invitation waits for
     * whoever opens the library with that verified address. Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.ShareBookResponse shareBook(library.v1.Library.ShareBookRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getShareBookMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListShares lists the invitations the caller received (incoming) or made (outgoing). Permission: library:book:read.
     * </pre>
     */
    public library.v1.Library.ListSharesResponse listShares(library.v1.Library.ListSharesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListSharesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RespondShare accepts or declines an invitation; every failure is NOT_FOUND share_not_found. Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.RespondShareResponse respondShare(library.v1.Library.RespondShareRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRespondShareMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RevokeShare takes a share back: the entry of the recipient turns revoked (the notes stay, the file goes).
     * Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.RevokeShareResponse revokeShare(library.v1.Library.RevokeShareRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRevokeShareMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateInvite makes an invite link for a book; the token is in the answer once and is stored hashed. Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.CreateInviteResponse createInvite(library.v1.Library.CreateInviteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateInviteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListInvites lists the invite links of the caller. Permission: library:book:read.
     * </pre>
     */
    public library.v1.Library.ListInvitesResponse listInvites(library.v1.Library.ListInvitesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListInvitesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RevokeInvite switches an invite link off. Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.RevokeInviteResponse revokeInvite(library.v1.Library.RevokeInviteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRevokeInviteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PreviewInvite tells the title and who shares it, nothing more. Every failure is NOT_FOUND invite_not_found. Permission: library:book:read.
     * </pre>
     */
    public library.v1.Library.PreviewInviteResponse previewInvite(library.v1.Library.PreviewInviteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPreviewInviteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RedeemInvite adds the book to the library of the caller (origin shared). Rate limited. Permission: library:book:write.
     * </pre>
     */
    public library.v1.Library.RedeemInviteResponse redeemInvite(library.v1.Library.RedeemInviteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRedeemInviteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetSettings returns the settings of the library. Permission: library:settings:read.
     * </pre>
     */
    public library.v1.Library.GetSettingsResponse getSettings(library.v1.Library.GetSettingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSettingsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateSettings changes them. Permission: library:settings:write.
     * </pre>
     */
    public library.v1.Library.UpdateSettingsResponse updateSettings(library.v1.Library.UpdateSettingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateSettingsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetUserQuota returns what a user takes, the limit set for the user and the limit in effect. Permission: library:quota:read.
     * </pre>
     */
    public library.v1.Library.GetUserQuotaResponse getUserQuota(library.v1.Library.GetUserQuotaRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetUserQuotaMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetUserQuota sets the own limit of a user (0: the default again). Permission: library:quota:write.
     * </pre>
     */
    public library.v1.Library.SetUserQuotaResponse setUserQuota(library.v1.Library.SetUserQuotaRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetUserQuotaMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RecalculateUsage recomputes what a user takes from the blobs the user pays for. Permission: library:quota:write.
     * </pre>
     */
    public library.v1.Library.RecalculateUsageResponse recalculateUsage(library.v1.Library.RecalculateUsageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRecalculateUsageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CleanSystemFund tidies what no user pays for: it gives the payment of a file that people still hold to the earliest holder whose
     * quota has room, and collects the files nobody holds that have waited a few minutes. It deletes no book of any user. Answers with
     * what it did and what the fund holds afterwards. Permission: library:quota:write.
     * </pre>
     */
    public library.v1.Library.CleanSystemFundResponse cleanSystemFund(library.v1.Library.CleanSystemFundRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCleanSystemFundMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service LibraryService.
   * <pre>
   * LibraryService keeps the ebooks (EPUB, PDF and MOBI/AZW3 without DRM) of the users, what they read of them (position, highlights, notes, time) and who
   * they share them with. A file is stored once, by the sha256 of its content (the blob); a user holds a book (an entry of the
   * own library) that points at a blob, so a second upload or a share costs no disk. The owner of the storage quota is the user who
   * uploaded the blob first (the payer). The reading state belongs to the user and the blob, not to the entry, so it survives a
   * revoked share and an entry saved later.
   * Codes are lowercase strings:
   *   format: epub | pdf | mobi (a Kindle book without DRM: .mobi or .azw3)          origin: uploaded | shared          state: active | revoked
   *   annotation kind: highlight | note | bookmark
   *   share status: pending | accepted | declined | revoked
   * A locator is JSON: {"type":"epub-cfi","cfi":"epubcfi(...)"} or {"type":"pdf","page":N,"rects":[[x,y,w,h]...]} with the
   * rectangles normalised 0..1 on the page. Errors carry a stable `reason` (see reasons.json of the service) and params.
   * </pre>
   */
  public static final class LibraryServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<LibraryServiceFutureStub> {
    private LibraryServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LibraryServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LibraryServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListShelf lists the shelf of a workspace, newest first, a page at a time (page_size, page_token, next_page_token) and
     * optionally only the books that match a query: for the personal workspace the books of the caller (own and shared with them),
     * for a family the books its members put on the shelf. INVALID_ARGUMENT invalid_page_token for a token this list did not give. Permission: library:book:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.ListShelfResponse> listShelf(
        library.v1.Library.ListShelfRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListShelfMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetBook returns one entry of the library of the caller. Permission: library:book:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.GetBookResponse> getBook(
        library.v1.Library.GetBookRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetBookMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateBook changes the title, author or language of an entry (the metadata is the caller's own). Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.UpdateBookResponse> updateBook(
        library.v1.Library.UpdateBookRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateBookMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RemoveBookCover takes the chosen cover of an entry away (the entry shows the cover of the file again) and gives its bytes back
     * to the quota. Not an error when there is none. Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.RemoveBookCoverResponse> removeBookCover(
        library.v1.Library.RemoveBookCoverRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRemoveBookCoverMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetBookFavorite marks an entry of the caller as a favourite, or takes the mark away. It is the caller's own mark: it changes nothing
     * for others who hold the file and does not change the version of the entry. Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.SetBookFavoriteResponse> setBookFavorite(
        library.v1.Library.SetBookFavoriteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetBookFavoriteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteBook removes an entry of the library of the caller. The file goes when nobody holds it any more; the storage the caller
     * paid for is handed over to another holder or to the system. Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.DeleteBookResponse> deleteBook(
        library.v1.Library.DeleteBookRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteBookMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateFileUrl makes a signed URL (valid 10 minutes) of the file, for the HTTP plane that serves it with Range. The entry has
     * to be active and the caller's, or (workspace_id) on the shelf of a family the caller belongs to. Permission: library:book:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.CreateFileUrlResponse> createFileUrl(
        library.v1.Library.CreateFileUrlRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateFileUrlMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetBookForKnowledge is for the knowledge service (the service token, role knowledge_client; no user is signed in): the facts
     * of an active book of the user, owned by them, and a signed URL of its file (valid 10 minutes) so the service reads the text
     * to index it. A book that is not the user's, or that is gone, is NOT_FOUND. Permission: library:knowledge:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.GetBookForKnowledgeResponse> getBookForKnowledge(
        library.v1.Library.GetBookForKnowledgeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetBookForKnowledgeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ShareToWorkspace puts a book of the caller on the shelf of a family they belong to. Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.ShareToWorkspaceResponse> shareToWorkspace(
        library.v1.Library.ShareToWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getShareToWorkspaceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UnshareFromWorkspace takes a book off the shelf of a family: the one who put it there or an owner/admin of the family.
     * Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.UnshareFromWorkspaceResponse> unshareFromWorkspace(
        library.v1.Library.UnshareFromWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUnshareFromWorkspaceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SaveToMyLibrary keeps a book of a family shelf in the own library (an entry of origin shared; no disk, no quota).
     * Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.SaveToMyLibraryResponse> saveToMyLibrary(
        library.v1.Library.SaveToMyLibraryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveToMyLibraryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetPosition returns where the caller stopped reading a book (NOT_FOUND-free: an empty answer when there is none).
     * Permission: library:book:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.GetPositionResponse> getPosition(
        library.v1.Library.GetPositionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPositionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PutPosition saves the position when it is newer (by read_at) than the stored one; the answer is the position that stands.
     * Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.PutPositionResponse> putPosition(
        library.v1.Library.PutPositionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPutPositionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListPositions returns the positions of every book of the caller (for the first sync of a device). Permission: library:book:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.ListPositionsResponse> listPositions(
        library.v1.Library.ListPositionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPositionsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListAnnotations returns the highlights, notes and bookmarks of the caller changed after a cursor (seq), tombstones
     * included, so a device can pull what the others wrote. Permission: library:book:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.ListAnnotationsResponse> listAnnotations(
        library.v1.Library.ListAnnotationsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListAnnotationsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpsertAnnotations writes a batch of annotations; ids come from the client, so a retry changes nothing; the later updated_at
     * wins. Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.UpsertAnnotationsResponse> upsertAnnotations(
        library.v1.Library.UpsertAnnotationsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpsertAnnotationsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RecordSessions writes a batch of reading sessions; ids come from the client, so a retry changes nothing. Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.RecordSessionsResponse> recordSessions(
        library.v1.Library.RecordSessionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRecordSessionsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetStats returns the reading time per day, the books finished and the streak, by days of the time zone of the caller.
     * Permission: library:book:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.GetStatsResponse> getStats(
        library.v1.Library.GetStatsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetStatsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListBookStats lists the time the caller read each book (and how far they are), the most read first, a page at a time; or, with
     * content_ids, just those books. Permission: library:book:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.ListBookStatsResponse> listBookStats(
        library.v1.Library.ListBookStatsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListBookStatsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ResetBookStats deletes the reading time the caller recorded for one book (by content id). When the caller no longer holds the
     * book, the reading position goes too (nothing is left to resume). A book still in the library keeps its position.
     * Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.ResetBookStatsResponse> resetBookStats(
        library.v1.Library.ResetBookStatsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResetBookStatsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetMyStorage returns what the caller's uploads take and the limit in effect. Permission: library:book:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.GetMyStorageResponse> getMyStorage(
        library.v1.Library.GetMyStorageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMyStorageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ShareBook invites a person, by e-mail, to read a book of the caller. The e-mail is not looked up: the invitation waits for
     * whoever opens the library with that verified address. Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.ShareBookResponse> shareBook(
        library.v1.Library.ShareBookRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getShareBookMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListShares lists the invitations the caller received (incoming) or made (outgoing). Permission: library:book:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.ListSharesResponse> listShares(
        library.v1.Library.ListSharesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListSharesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RespondShare accepts or declines an invitation; every failure is NOT_FOUND share_not_found. Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.RespondShareResponse> respondShare(
        library.v1.Library.RespondShareRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRespondShareMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RevokeShare takes a share back: the entry of the recipient turns revoked (the notes stay, the file goes).
     * Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.RevokeShareResponse> revokeShare(
        library.v1.Library.RevokeShareRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRevokeShareMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateInvite makes an invite link for a book; the token is in the answer once and is stored hashed. Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.CreateInviteResponse> createInvite(
        library.v1.Library.CreateInviteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateInviteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListInvites lists the invite links of the caller. Permission: library:book:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.ListInvitesResponse> listInvites(
        library.v1.Library.ListInvitesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListInvitesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RevokeInvite switches an invite link off. Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.RevokeInviteResponse> revokeInvite(
        library.v1.Library.RevokeInviteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRevokeInviteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PreviewInvite tells the title and who shares it, nothing more. Every failure is NOT_FOUND invite_not_found. Permission: library:book:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.PreviewInviteResponse> previewInvite(
        library.v1.Library.PreviewInviteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPreviewInviteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RedeemInvite adds the book to the library of the caller (origin shared). Rate limited. Permission: library:book:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.RedeemInviteResponse> redeemInvite(
        library.v1.Library.RedeemInviteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRedeemInviteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetSettings returns the settings of the library. Permission: library:settings:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.GetSettingsResponse> getSettings(
        library.v1.Library.GetSettingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSettingsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateSettings changes them. Permission: library:settings:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.UpdateSettingsResponse> updateSettings(
        library.v1.Library.UpdateSettingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateSettingsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetUserQuota returns what a user takes, the limit set for the user and the limit in effect. Permission: library:quota:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.GetUserQuotaResponse> getUserQuota(
        library.v1.Library.GetUserQuotaRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetUserQuotaMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetUserQuota sets the own limit of a user (0: the default again). Permission: library:quota:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.SetUserQuotaResponse> setUserQuota(
        library.v1.Library.SetUserQuotaRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetUserQuotaMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RecalculateUsage recomputes what a user takes from the blobs the user pays for. Permission: library:quota:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.RecalculateUsageResponse> recalculateUsage(
        library.v1.Library.RecalculateUsageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRecalculateUsageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CleanSystemFund tidies what no user pays for: it gives the payment of a file that people still hold to the earliest holder whose
     * quota has room, and collects the files nobody holds that have waited a few minutes. It deletes no book of any user. Answers with
     * what it did and what the fund holds afterwards. Permission: library:quota:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<library.v1.Library.CleanSystemFundResponse> cleanSystemFund(
        library.v1.Library.CleanSystemFundRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCleanSystemFundMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_SHELF = 0;
  private static final int METHODID_GET_BOOK = 1;
  private static final int METHODID_UPDATE_BOOK = 2;
  private static final int METHODID_REMOVE_BOOK_COVER = 3;
  private static final int METHODID_SET_BOOK_FAVORITE = 4;
  private static final int METHODID_DELETE_BOOK = 5;
  private static final int METHODID_CREATE_FILE_URL = 6;
  private static final int METHODID_GET_BOOK_FOR_KNOWLEDGE = 7;
  private static final int METHODID_SHARE_TO_WORKSPACE = 8;
  private static final int METHODID_UNSHARE_FROM_WORKSPACE = 9;
  private static final int METHODID_SAVE_TO_MY_LIBRARY = 10;
  private static final int METHODID_GET_POSITION = 11;
  private static final int METHODID_PUT_POSITION = 12;
  private static final int METHODID_LIST_POSITIONS = 13;
  private static final int METHODID_LIST_ANNOTATIONS = 14;
  private static final int METHODID_UPSERT_ANNOTATIONS = 15;
  private static final int METHODID_RECORD_SESSIONS = 16;
  private static final int METHODID_GET_STATS = 17;
  private static final int METHODID_LIST_BOOK_STATS = 18;
  private static final int METHODID_RESET_BOOK_STATS = 19;
  private static final int METHODID_GET_MY_STORAGE = 20;
  private static final int METHODID_SHARE_BOOK = 21;
  private static final int METHODID_LIST_SHARES = 22;
  private static final int METHODID_RESPOND_SHARE = 23;
  private static final int METHODID_REVOKE_SHARE = 24;
  private static final int METHODID_CREATE_INVITE = 25;
  private static final int METHODID_LIST_INVITES = 26;
  private static final int METHODID_REVOKE_INVITE = 27;
  private static final int METHODID_PREVIEW_INVITE = 28;
  private static final int METHODID_REDEEM_INVITE = 29;
  private static final int METHODID_GET_SETTINGS = 30;
  private static final int METHODID_UPDATE_SETTINGS = 31;
  private static final int METHODID_GET_USER_QUOTA = 32;
  private static final int METHODID_SET_USER_QUOTA = 33;
  private static final int METHODID_RECALCULATE_USAGE = 34;
  private static final int METHODID_CLEAN_SYSTEM_FUND = 35;
  private static final int METHODID_UPLOAD_BOOK = 36;
  private static final int METHODID_SET_BOOK_COVER = 37;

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
        case METHODID_LIST_SHELF:
          serviceImpl.listShelf((library.v1.Library.ListShelfRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.ListShelfResponse>) responseObserver);
          break;
        case METHODID_GET_BOOK:
          serviceImpl.getBook((library.v1.Library.GetBookRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.GetBookResponse>) responseObserver);
          break;
        case METHODID_UPDATE_BOOK:
          serviceImpl.updateBook((library.v1.Library.UpdateBookRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.UpdateBookResponse>) responseObserver);
          break;
        case METHODID_REMOVE_BOOK_COVER:
          serviceImpl.removeBookCover((library.v1.Library.RemoveBookCoverRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.RemoveBookCoverResponse>) responseObserver);
          break;
        case METHODID_SET_BOOK_FAVORITE:
          serviceImpl.setBookFavorite((library.v1.Library.SetBookFavoriteRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.SetBookFavoriteResponse>) responseObserver);
          break;
        case METHODID_DELETE_BOOK:
          serviceImpl.deleteBook((library.v1.Library.DeleteBookRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.DeleteBookResponse>) responseObserver);
          break;
        case METHODID_CREATE_FILE_URL:
          serviceImpl.createFileUrl((library.v1.Library.CreateFileUrlRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.CreateFileUrlResponse>) responseObserver);
          break;
        case METHODID_GET_BOOK_FOR_KNOWLEDGE:
          serviceImpl.getBookForKnowledge((library.v1.Library.GetBookForKnowledgeRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.GetBookForKnowledgeResponse>) responseObserver);
          break;
        case METHODID_SHARE_TO_WORKSPACE:
          serviceImpl.shareToWorkspace((library.v1.Library.ShareToWorkspaceRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.ShareToWorkspaceResponse>) responseObserver);
          break;
        case METHODID_UNSHARE_FROM_WORKSPACE:
          serviceImpl.unshareFromWorkspace((library.v1.Library.UnshareFromWorkspaceRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.UnshareFromWorkspaceResponse>) responseObserver);
          break;
        case METHODID_SAVE_TO_MY_LIBRARY:
          serviceImpl.saveToMyLibrary((library.v1.Library.SaveToMyLibraryRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.SaveToMyLibraryResponse>) responseObserver);
          break;
        case METHODID_GET_POSITION:
          serviceImpl.getPosition((library.v1.Library.GetPositionRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.GetPositionResponse>) responseObserver);
          break;
        case METHODID_PUT_POSITION:
          serviceImpl.putPosition((library.v1.Library.PutPositionRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.PutPositionResponse>) responseObserver);
          break;
        case METHODID_LIST_POSITIONS:
          serviceImpl.listPositions((library.v1.Library.ListPositionsRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.ListPositionsResponse>) responseObserver);
          break;
        case METHODID_LIST_ANNOTATIONS:
          serviceImpl.listAnnotations((library.v1.Library.ListAnnotationsRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.ListAnnotationsResponse>) responseObserver);
          break;
        case METHODID_UPSERT_ANNOTATIONS:
          serviceImpl.upsertAnnotations((library.v1.Library.UpsertAnnotationsRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.UpsertAnnotationsResponse>) responseObserver);
          break;
        case METHODID_RECORD_SESSIONS:
          serviceImpl.recordSessions((library.v1.Library.RecordSessionsRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.RecordSessionsResponse>) responseObserver);
          break;
        case METHODID_GET_STATS:
          serviceImpl.getStats((library.v1.Library.GetStatsRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.GetStatsResponse>) responseObserver);
          break;
        case METHODID_LIST_BOOK_STATS:
          serviceImpl.listBookStats((library.v1.Library.ListBookStatsRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.ListBookStatsResponse>) responseObserver);
          break;
        case METHODID_RESET_BOOK_STATS:
          serviceImpl.resetBookStats((library.v1.Library.ResetBookStatsRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.ResetBookStatsResponse>) responseObserver);
          break;
        case METHODID_GET_MY_STORAGE:
          serviceImpl.getMyStorage((library.v1.Library.GetMyStorageRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.GetMyStorageResponse>) responseObserver);
          break;
        case METHODID_SHARE_BOOK:
          serviceImpl.shareBook((library.v1.Library.ShareBookRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.ShareBookResponse>) responseObserver);
          break;
        case METHODID_LIST_SHARES:
          serviceImpl.listShares((library.v1.Library.ListSharesRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.ListSharesResponse>) responseObserver);
          break;
        case METHODID_RESPOND_SHARE:
          serviceImpl.respondShare((library.v1.Library.RespondShareRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.RespondShareResponse>) responseObserver);
          break;
        case METHODID_REVOKE_SHARE:
          serviceImpl.revokeShare((library.v1.Library.RevokeShareRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.RevokeShareResponse>) responseObserver);
          break;
        case METHODID_CREATE_INVITE:
          serviceImpl.createInvite((library.v1.Library.CreateInviteRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.CreateInviteResponse>) responseObserver);
          break;
        case METHODID_LIST_INVITES:
          serviceImpl.listInvites((library.v1.Library.ListInvitesRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.ListInvitesResponse>) responseObserver);
          break;
        case METHODID_REVOKE_INVITE:
          serviceImpl.revokeInvite((library.v1.Library.RevokeInviteRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.RevokeInviteResponse>) responseObserver);
          break;
        case METHODID_PREVIEW_INVITE:
          serviceImpl.previewInvite((library.v1.Library.PreviewInviteRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.PreviewInviteResponse>) responseObserver);
          break;
        case METHODID_REDEEM_INVITE:
          serviceImpl.redeemInvite((library.v1.Library.RedeemInviteRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.RedeemInviteResponse>) responseObserver);
          break;
        case METHODID_GET_SETTINGS:
          serviceImpl.getSettings((library.v1.Library.GetSettingsRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.GetSettingsResponse>) responseObserver);
          break;
        case METHODID_UPDATE_SETTINGS:
          serviceImpl.updateSettings((library.v1.Library.UpdateSettingsRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.UpdateSettingsResponse>) responseObserver);
          break;
        case METHODID_GET_USER_QUOTA:
          serviceImpl.getUserQuota((library.v1.Library.GetUserQuotaRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.GetUserQuotaResponse>) responseObserver);
          break;
        case METHODID_SET_USER_QUOTA:
          serviceImpl.setUserQuota((library.v1.Library.SetUserQuotaRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.SetUserQuotaResponse>) responseObserver);
          break;
        case METHODID_RECALCULATE_USAGE:
          serviceImpl.recalculateUsage((library.v1.Library.RecalculateUsageRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.RecalculateUsageResponse>) responseObserver);
          break;
        case METHODID_CLEAN_SYSTEM_FUND:
          serviceImpl.cleanSystemFund((library.v1.Library.CleanSystemFundRequest) request,
              (io.grpc.stub.StreamObserver<library.v1.Library.CleanSystemFundResponse>) responseObserver);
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
        case METHODID_UPLOAD_BOOK:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.uploadBook(
              (io.grpc.stub.StreamObserver<library.v1.Library.UploadBookResponse>) responseObserver);
        case METHODID_SET_BOOK_COVER:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.setBookCover(
              (io.grpc.stub.StreamObserver<library.v1.Library.SetBookCoverResponse>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getUploadBookMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              library.v1.Library.UploadBookRequest,
              library.v1.Library.UploadBookResponse>(
                service, METHODID_UPLOAD_BOOK)))
        .addMethod(
          getListShelfMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.ListShelfRequest,
              library.v1.Library.ListShelfResponse>(
                service, METHODID_LIST_SHELF)))
        .addMethod(
          getGetBookMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.GetBookRequest,
              library.v1.Library.GetBookResponse>(
                service, METHODID_GET_BOOK)))
        .addMethod(
          getUpdateBookMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.UpdateBookRequest,
              library.v1.Library.UpdateBookResponse>(
                service, METHODID_UPDATE_BOOK)))
        .addMethod(
          getSetBookCoverMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              library.v1.Library.SetBookCoverRequest,
              library.v1.Library.SetBookCoverResponse>(
                service, METHODID_SET_BOOK_COVER)))
        .addMethod(
          getRemoveBookCoverMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.RemoveBookCoverRequest,
              library.v1.Library.RemoveBookCoverResponse>(
                service, METHODID_REMOVE_BOOK_COVER)))
        .addMethod(
          getSetBookFavoriteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.SetBookFavoriteRequest,
              library.v1.Library.SetBookFavoriteResponse>(
                service, METHODID_SET_BOOK_FAVORITE)))
        .addMethod(
          getDeleteBookMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.DeleteBookRequest,
              library.v1.Library.DeleteBookResponse>(
                service, METHODID_DELETE_BOOK)))
        .addMethod(
          getCreateFileUrlMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.CreateFileUrlRequest,
              library.v1.Library.CreateFileUrlResponse>(
                service, METHODID_CREATE_FILE_URL)))
        .addMethod(
          getGetBookForKnowledgeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.GetBookForKnowledgeRequest,
              library.v1.Library.GetBookForKnowledgeResponse>(
                service, METHODID_GET_BOOK_FOR_KNOWLEDGE)))
        .addMethod(
          getShareToWorkspaceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.ShareToWorkspaceRequest,
              library.v1.Library.ShareToWorkspaceResponse>(
                service, METHODID_SHARE_TO_WORKSPACE)))
        .addMethod(
          getUnshareFromWorkspaceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.UnshareFromWorkspaceRequest,
              library.v1.Library.UnshareFromWorkspaceResponse>(
                service, METHODID_UNSHARE_FROM_WORKSPACE)))
        .addMethod(
          getSaveToMyLibraryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.SaveToMyLibraryRequest,
              library.v1.Library.SaveToMyLibraryResponse>(
                service, METHODID_SAVE_TO_MY_LIBRARY)))
        .addMethod(
          getGetPositionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.GetPositionRequest,
              library.v1.Library.GetPositionResponse>(
                service, METHODID_GET_POSITION)))
        .addMethod(
          getPutPositionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.PutPositionRequest,
              library.v1.Library.PutPositionResponse>(
                service, METHODID_PUT_POSITION)))
        .addMethod(
          getListPositionsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.ListPositionsRequest,
              library.v1.Library.ListPositionsResponse>(
                service, METHODID_LIST_POSITIONS)))
        .addMethod(
          getListAnnotationsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.ListAnnotationsRequest,
              library.v1.Library.ListAnnotationsResponse>(
                service, METHODID_LIST_ANNOTATIONS)))
        .addMethod(
          getUpsertAnnotationsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.UpsertAnnotationsRequest,
              library.v1.Library.UpsertAnnotationsResponse>(
                service, METHODID_UPSERT_ANNOTATIONS)))
        .addMethod(
          getRecordSessionsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.RecordSessionsRequest,
              library.v1.Library.RecordSessionsResponse>(
                service, METHODID_RECORD_SESSIONS)))
        .addMethod(
          getGetStatsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.GetStatsRequest,
              library.v1.Library.GetStatsResponse>(
                service, METHODID_GET_STATS)))
        .addMethod(
          getListBookStatsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.ListBookStatsRequest,
              library.v1.Library.ListBookStatsResponse>(
                service, METHODID_LIST_BOOK_STATS)))
        .addMethod(
          getResetBookStatsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.ResetBookStatsRequest,
              library.v1.Library.ResetBookStatsResponse>(
                service, METHODID_RESET_BOOK_STATS)))
        .addMethod(
          getGetMyStorageMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.GetMyStorageRequest,
              library.v1.Library.GetMyStorageResponse>(
                service, METHODID_GET_MY_STORAGE)))
        .addMethod(
          getShareBookMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.ShareBookRequest,
              library.v1.Library.ShareBookResponse>(
                service, METHODID_SHARE_BOOK)))
        .addMethod(
          getListSharesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.ListSharesRequest,
              library.v1.Library.ListSharesResponse>(
                service, METHODID_LIST_SHARES)))
        .addMethod(
          getRespondShareMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.RespondShareRequest,
              library.v1.Library.RespondShareResponse>(
                service, METHODID_RESPOND_SHARE)))
        .addMethod(
          getRevokeShareMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.RevokeShareRequest,
              library.v1.Library.RevokeShareResponse>(
                service, METHODID_REVOKE_SHARE)))
        .addMethod(
          getCreateInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.CreateInviteRequest,
              library.v1.Library.CreateInviteResponse>(
                service, METHODID_CREATE_INVITE)))
        .addMethod(
          getListInvitesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.ListInvitesRequest,
              library.v1.Library.ListInvitesResponse>(
                service, METHODID_LIST_INVITES)))
        .addMethod(
          getRevokeInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.RevokeInviteRequest,
              library.v1.Library.RevokeInviteResponse>(
                service, METHODID_REVOKE_INVITE)))
        .addMethod(
          getPreviewInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.PreviewInviteRequest,
              library.v1.Library.PreviewInviteResponse>(
                service, METHODID_PREVIEW_INVITE)))
        .addMethod(
          getRedeemInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.RedeemInviteRequest,
              library.v1.Library.RedeemInviteResponse>(
                service, METHODID_REDEEM_INVITE)))
        .addMethod(
          getGetSettingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.GetSettingsRequest,
              library.v1.Library.GetSettingsResponse>(
                service, METHODID_GET_SETTINGS)))
        .addMethod(
          getUpdateSettingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.UpdateSettingsRequest,
              library.v1.Library.UpdateSettingsResponse>(
                service, METHODID_UPDATE_SETTINGS)))
        .addMethod(
          getGetUserQuotaMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.GetUserQuotaRequest,
              library.v1.Library.GetUserQuotaResponse>(
                service, METHODID_GET_USER_QUOTA)))
        .addMethod(
          getSetUserQuotaMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.SetUserQuotaRequest,
              library.v1.Library.SetUserQuotaResponse>(
                service, METHODID_SET_USER_QUOTA)))
        .addMethod(
          getRecalculateUsageMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.RecalculateUsageRequest,
              library.v1.Library.RecalculateUsageResponse>(
                service, METHODID_RECALCULATE_USAGE)))
        .addMethod(
          getCleanSystemFundMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              library.v1.Library.CleanSystemFundRequest,
              library.v1.Library.CleanSystemFundResponse>(
                service, METHODID_CLEAN_SYSTEM_FUND)))
        .build();
  }

  private static abstract class LibraryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    LibraryServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return library.v1.Library.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("LibraryService");
    }
  }

  private static final class LibraryServiceFileDescriptorSupplier
      extends LibraryServiceBaseDescriptorSupplier {
    LibraryServiceFileDescriptorSupplier() {}
  }

  private static final class LibraryServiceMethodDescriptorSupplier
      extends LibraryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    LibraryServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (LibraryServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new LibraryServiceFileDescriptorSupplier())
              .addMethod(getUploadBookMethod())
              .addMethod(getListShelfMethod())
              .addMethod(getGetBookMethod())
              .addMethod(getUpdateBookMethod())
              .addMethod(getSetBookCoverMethod())
              .addMethod(getRemoveBookCoverMethod())
              .addMethod(getSetBookFavoriteMethod())
              .addMethod(getDeleteBookMethod())
              .addMethod(getCreateFileUrlMethod())
              .addMethod(getGetBookForKnowledgeMethod())
              .addMethod(getShareToWorkspaceMethod())
              .addMethod(getUnshareFromWorkspaceMethod())
              .addMethod(getSaveToMyLibraryMethod())
              .addMethod(getGetPositionMethod())
              .addMethod(getPutPositionMethod())
              .addMethod(getListPositionsMethod())
              .addMethod(getListAnnotationsMethod())
              .addMethod(getUpsertAnnotationsMethod())
              .addMethod(getRecordSessionsMethod())
              .addMethod(getGetStatsMethod())
              .addMethod(getListBookStatsMethod())
              .addMethod(getResetBookStatsMethod())
              .addMethod(getGetMyStorageMethod())
              .addMethod(getShareBookMethod())
              .addMethod(getListSharesMethod())
              .addMethod(getRespondShareMethod())
              .addMethod(getRevokeShareMethod())
              .addMethod(getCreateInviteMethod())
              .addMethod(getListInvitesMethod())
              .addMethod(getRevokeInviteMethod())
              .addMethod(getPreviewInviteMethod())
              .addMethod(getRedeemInviteMethod())
              .addMethod(getGetSettingsMethod())
              .addMethod(getUpdateSettingsMethod())
              .addMethod(getGetUserQuotaMethod())
              .addMethod(getSetUserQuotaMethod())
              .addMethod(getRecalculateUsageMethod())
              .addMethod(getCleanSystemFundMethod())
              .build();
        }
      }
    }
    return result;
  }
}
