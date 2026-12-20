package chess.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * PuzzleService: puzzles, the puzzle rating, the daily puzzle and its streak.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: chess/v1/chess.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PuzzleServiceGrpc {

  private PuzzleServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "chess.v1.PuzzleService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.NextPuzzleRequest,
      chess.v1.Chess.NextPuzzleResponse> getNextPuzzleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NextPuzzle",
      requestType = chess.v1.Chess.NextPuzzleRequest.class,
      responseType = chess.v1.Chess.NextPuzzleResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.NextPuzzleRequest,
      chess.v1.Chess.NextPuzzleResponse> getNextPuzzleMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.NextPuzzleRequest, chess.v1.Chess.NextPuzzleResponse> getNextPuzzleMethod;
    if ((getNextPuzzleMethod = PuzzleServiceGrpc.getNextPuzzleMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getNextPuzzleMethod = PuzzleServiceGrpc.getNextPuzzleMethod) == null) {
          PuzzleServiceGrpc.getNextPuzzleMethod = getNextPuzzleMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.NextPuzzleRequest, chess.v1.Chess.NextPuzzleResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NextPuzzle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.NextPuzzleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.NextPuzzleResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("NextPuzzle"))
              .build();
        }
      }
    }
    return getNextPuzzleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.SubmitPuzzleRequest,
      chess.v1.Chess.SubmitPuzzleResponse> getSubmitPuzzleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SubmitPuzzle",
      requestType = chess.v1.Chess.SubmitPuzzleRequest.class,
      responseType = chess.v1.Chess.SubmitPuzzleResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.SubmitPuzzleRequest,
      chess.v1.Chess.SubmitPuzzleResponse> getSubmitPuzzleMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.SubmitPuzzleRequest, chess.v1.Chess.SubmitPuzzleResponse> getSubmitPuzzleMethod;
    if ((getSubmitPuzzleMethod = PuzzleServiceGrpc.getSubmitPuzzleMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getSubmitPuzzleMethod = PuzzleServiceGrpc.getSubmitPuzzleMethod) == null) {
          PuzzleServiceGrpc.getSubmitPuzzleMethod = getSubmitPuzzleMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.SubmitPuzzleRequest, chess.v1.Chess.SubmitPuzzleResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SubmitPuzzle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.SubmitPuzzleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.SubmitPuzzleResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("SubmitPuzzle"))
              .build();
        }
      }
    }
    return getSubmitPuzzleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.ListPuzzleThemesRequest,
      chess.v1.Chess.ListPuzzleThemesResponse> getListPuzzleThemesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPuzzleThemes",
      requestType = chess.v1.Chess.ListPuzzleThemesRequest.class,
      responseType = chess.v1.Chess.ListPuzzleThemesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.ListPuzzleThemesRequest,
      chess.v1.Chess.ListPuzzleThemesResponse> getListPuzzleThemesMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.ListPuzzleThemesRequest, chess.v1.Chess.ListPuzzleThemesResponse> getListPuzzleThemesMethod;
    if ((getListPuzzleThemesMethod = PuzzleServiceGrpc.getListPuzzleThemesMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getListPuzzleThemesMethod = PuzzleServiceGrpc.getListPuzzleThemesMethod) == null) {
          PuzzleServiceGrpc.getListPuzzleThemesMethod = getListPuzzleThemesMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.ListPuzzleThemesRequest, chess.v1.Chess.ListPuzzleThemesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPuzzleThemes"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ListPuzzleThemesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ListPuzzleThemesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("ListPuzzleThemes"))
              .build();
        }
      }
    }
    return getListPuzzleThemesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.ListWorksheetPuzzlesRequest,
      chess.v1.Chess.ListWorksheetPuzzlesResponse> getListWorksheetPuzzlesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListWorksheetPuzzles",
      requestType = chess.v1.Chess.ListWorksheetPuzzlesRequest.class,
      responseType = chess.v1.Chess.ListWorksheetPuzzlesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.ListWorksheetPuzzlesRequest,
      chess.v1.Chess.ListWorksheetPuzzlesResponse> getListWorksheetPuzzlesMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.ListWorksheetPuzzlesRequest, chess.v1.Chess.ListWorksheetPuzzlesResponse> getListWorksheetPuzzlesMethod;
    if ((getListWorksheetPuzzlesMethod = PuzzleServiceGrpc.getListWorksheetPuzzlesMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getListWorksheetPuzzlesMethod = PuzzleServiceGrpc.getListWorksheetPuzzlesMethod) == null) {
          PuzzleServiceGrpc.getListWorksheetPuzzlesMethod = getListWorksheetPuzzlesMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.ListWorksheetPuzzlesRequest, chess.v1.Chess.ListWorksheetPuzzlesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListWorksheetPuzzles"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ListWorksheetPuzzlesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ListWorksheetPuzzlesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("ListWorksheetPuzzles"))
              .build();
        }
      }
    }
    return getListWorksheetPuzzlesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.RecordWorksheetRequest,
      chess.v1.Chess.RecordWorksheetResponse> getRecordWorksheetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RecordWorksheet",
      requestType = chess.v1.Chess.RecordWorksheetRequest.class,
      responseType = chess.v1.Chess.RecordWorksheetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.RecordWorksheetRequest,
      chess.v1.Chess.RecordWorksheetResponse> getRecordWorksheetMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.RecordWorksheetRequest, chess.v1.Chess.RecordWorksheetResponse> getRecordWorksheetMethod;
    if ((getRecordWorksheetMethod = PuzzleServiceGrpc.getRecordWorksheetMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getRecordWorksheetMethod = PuzzleServiceGrpc.getRecordWorksheetMethod) == null) {
          PuzzleServiceGrpc.getRecordWorksheetMethod = getRecordWorksheetMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.RecordWorksheetRequest, chess.v1.Chess.RecordWorksheetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RecordWorksheet"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.RecordWorksheetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.RecordWorksheetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("RecordWorksheet"))
              .build();
        }
      }
    }
    return getRecordWorksheetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.SaveWorksheetRequest,
      chess.v1.Chess.SaveWorksheetResponse> getSaveWorksheetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveWorksheet",
      requestType = chess.v1.Chess.SaveWorksheetRequest.class,
      responseType = chess.v1.Chess.SaveWorksheetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.SaveWorksheetRequest,
      chess.v1.Chess.SaveWorksheetResponse> getSaveWorksheetMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.SaveWorksheetRequest, chess.v1.Chess.SaveWorksheetResponse> getSaveWorksheetMethod;
    if ((getSaveWorksheetMethod = PuzzleServiceGrpc.getSaveWorksheetMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getSaveWorksheetMethod = PuzzleServiceGrpc.getSaveWorksheetMethod) == null) {
          PuzzleServiceGrpc.getSaveWorksheetMethod = getSaveWorksheetMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.SaveWorksheetRequest, chess.v1.Chess.SaveWorksheetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveWorksheet"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.SaveWorksheetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.SaveWorksheetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("SaveWorksheet"))
              .build();
        }
      }
    }
    return getSaveWorksheetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.ShortenWorksheetRequest,
      chess.v1.Chess.ShortenWorksheetResponse> getShortenWorksheetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ShortenWorksheet",
      requestType = chess.v1.Chess.ShortenWorksheetRequest.class,
      responseType = chess.v1.Chess.ShortenWorksheetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.ShortenWorksheetRequest,
      chess.v1.Chess.ShortenWorksheetResponse> getShortenWorksheetMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.ShortenWorksheetRequest, chess.v1.Chess.ShortenWorksheetResponse> getShortenWorksheetMethod;
    if ((getShortenWorksheetMethod = PuzzleServiceGrpc.getShortenWorksheetMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getShortenWorksheetMethod = PuzzleServiceGrpc.getShortenWorksheetMethod) == null) {
          PuzzleServiceGrpc.getShortenWorksheetMethod = getShortenWorksheetMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.ShortenWorksheetRequest, chess.v1.Chess.ShortenWorksheetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ShortenWorksheet"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ShortenWorksheetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ShortenWorksheetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("ShortenWorksheet"))
              .build();
        }
      }
    }
    return getShortenWorksheetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.ListWorksheetsRequest,
      chess.v1.Chess.ListWorksheetsResponse> getListWorksheetsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListWorksheets",
      requestType = chess.v1.Chess.ListWorksheetsRequest.class,
      responseType = chess.v1.Chess.ListWorksheetsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.ListWorksheetsRequest,
      chess.v1.Chess.ListWorksheetsResponse> getListWorksheetsMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.ListWorksheetsRequest, chess.v1.Chess.ListWorksheetsResponse> getListWorksheetsMethod;
    if ((getListWorksheetsMethod = PuzzleServiceGrpc.getListWorksheetsMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getListWorksheetsMethod = PuzzleServiceGrpc.getListWorksheetsMethod) == null) {
          PuzzleServiceGrpc.getListWorksheetsMethod = getListWorksheetsMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.ListWorksheetsRequest, chess.v1.Chess.ListWorksheetsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListWorksheets"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ListWorksheetsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ListWorksheetsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("ListWorksheets"))
              .build();
        }
      }
    }
    return getListWorksheetsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.DeleteWorksheetRequest,
      chess.v1.Chess.DeleteWorksheetResponse> getDeleteWorksheetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteWorksheet",
      requestType = chess.v1.Chess.DeleteWorksheetRequest.class,
      responseType = chess.v1.Chess.DeleteWorksheetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.DeleteWorksheetRequest,
      chess.v1.Chess.DeleteWorksheetResponse> getDeleteWorksheetMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.DeleteWorksheetRequest, chess.v1.Chess.DeleteWorksheetResponse> getDeleteWorksheetMethod;
    if ((getDeleteWorksheetMethod = PuzzleServiceGrpc.getDeleteWorksheetMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getDeleteWorksheetMethod = PuzzleServiceGrpc.getDeleteWorksheetMethod) == null) {
          PuzzleServiceGrpc.getDeleteWorksheetMethod = getDeleteWorksheetMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.DeleteWorksheetRequest, chess.v1.Chess.DeleteWorksheetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteWorksheet"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.DeleteWorksheetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.DeleteWorksheetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("DeleteWorksheet"))
              .build();
        }
      }
    }
    return getDeleteWorksheetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.GetDailyStatusRequest,
      chess.v1.Chess.GetDailyStatusResponse> getGetDailyStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDailyStatus",
      requestType = chess.v1.Chess.GetDailyStatusRequest.class,
      responseType = chess.v1.Chess.GetDailyStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.GetDailyStatusRequest,
      chess.v1.Chess.GetDailyStatusResponse> getGetDailyStatusMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.GetDailyStatusRequest, chess.v1.Chess.GetDailyStatusResponse> getGetDailyStatusMethod;
    if ((getGetDailyStatusMethod = PuzzleServiceGrpc.getGetDailyStatusMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getGetDailyStatusMethod = PuzzleServiceGrpc.getGetDailyStatusMethod) == null) {
          PuzzleServiceGrpc.getGetDailyStatusMethod = getGetDailyStatusMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.GetDailyStatusRequest, chess.v1.Chess.GetDailyStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDailyStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetDailyStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetDailyStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("GetDailyStatus"))
              .build();
        }
      }
    }
    return getGetDailyStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.GetDailyRequest,
      chess.v1.Chess.GetDailyResponse> getGetDailyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDaily",
      requestType = chess.v1.Chess.GetDailyRequest.class,
      responseType = chess.v1.Chess.GetDailyResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.GetDailyRequest,
      chess.v1.Chess.GetDailyResponse> getGetDailyMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.GetDailyRequest, chess.v1.Chess.GetDailyResponse> getGetDailyMethod;
    if ((getGetDailyMethod = PuzzleServiceGrpc.getGetDailyMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getGetDailyMethod = PuzzleServiceGrpc.getGetDailyMethod) == null) {
          PuzzleServiceGrpc.getGetDailyMethod = getGetDailyMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.GetDailyRequest, chess.v1.Chess.GetDailyResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDaily"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetDailyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetDailyResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("GetDaily"))
              .build();
        }
      }
    }
    return getGetDailyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.StartRushRequest,
      chess.v1.Chess.StartRushResponse> getStartRushMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StartRush",
      requestType = chess.v1.Chess.StartRushRequest.class,
      responseType = chess.v1.Chess.StartRushResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.StartRushRequest,
      chess.v1.Chess.StartRushResponse> getStartRushMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.StartRushRequest, chess.v1.Chess.StartRushResponse> getStartRushMethod;
    if ((getStartRushMethod = PuzzleServiceGrpc.getStartRushMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getStartRushMethod = PuzzleServiceGrpc.getStartRushMethod) == null) {
          PuzzleServiceGrpc.getStartRushMethod = getStartRushMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.StartRushRequest, chess.v1.Chess.StartRushResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StartRush"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.StartRushRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.StartRushResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("StartRush"))
              .build();
        }
      }
    }
    return getStartRushMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.EndRushRequest,
      chess.v1.Chess.EndRushResponse> getEndRushMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EndRush",
      requestType = chess.v1.Chess.EndRushRequest.class,
      responseType = chess.v1.Chess.EndRushResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.EndRushRequest,
      chess.v1.Chess.EndRushResponse> getEndRushMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.EndRushRequest, chess.v1.Chess.EndRushResponse> getEndRushMethod;
    if ((getEndRushMethod = PuzzleServiceGrpc.getEndRushMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getEndRushMethod = PuzzleServiceGrpc.getEndRushMethod) == null) {
          PuzzleServiceGrpc.getEndRushMethod = getEndRushMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.EndRushRequest, chess.v1.Chess.EndRushResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EndRush"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.EndRushRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.EndRushResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("EndRush"))
              .build();
        }
      }
    }
    return getEndRushMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.GetRushStatsRequest,
      chess.v1.Chess.GetRushStatsResponse> getGetRushStatsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRushStats",
      requestType = chess.v1.Chess.GetRushStatsRequest.class,
      responseType = chess.v1.Chess.GetRushStatsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.GetRushStatsRequest,
      chess.v1.Chess.GetRushStatsResponse> getGetRushStatsMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.GetRushStatsRequest, chess.v1.Chess.GetRushStatsResponse> getGetRushStatsMethod;
    if ((getGetRushStatsMethod = PuzzleServiceGrpc.getGetRushStatsMethod) == null) {
      synchronized (PuzzleServiceGrpc.class) {
        if ((getGetRushStatsMethod = PuzzleServiceGrpc.getGetRushStatsMethod) == null) {
          PuzzleServiceGrpc.getGetRushStatsMethod = getGetRushStatsMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.GetRushStatsRequest, chess.v1.Chess.GetRushStatsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRushStats"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetRushStatsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetRushStatsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleServiceMethodDescriptorSupplier("GetRushStats"))
              .build();
        }
      }
    }
    return getGetRushStatsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PuzzleServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PuzzleServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PuzzleServiceStub>() {
        @java.lang.Override
        public PuzzleServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PuzzleServiceStub(channel, callOptions);
        }
      };
    return PuzzleServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PuzzleServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PuzzleServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PuzzleServiceBlockingStub>() {
        @java.lang.Override
        public PuzzleServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PuzzleServiceBlockingStub(channel, callOptions);
        }
      };
    return PuzzleServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PuzzleServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PuzzleServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PuzzleServiceFutureStub>() {
        @java.lang.Override
        public PuzzleServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PuzzleServiceFutureStub(channel, callOptions);
        }
      };
    return PuzzleServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * PuzzleService: puzzles, the puzzle rating, the daily puzzle and its streak.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * NextPuzzle picks a puzzle for the session kind near the user's puzzle rating.
     * </pre>
     */
    default void nextPuzzle(chess.v1.Chess.NextPuzzleRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.NextPuzzleResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNextPuzzleMethod(), responseObserver);
    }

    /**
     * <pre>
     * SubmitPuzzle checks the moves the user played and updates the rating (once per puzzle) and the review schedule.
     * </pre>
     */
    default void submitPuzzle(chess.v1.Chess.SubmitPuzzleRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.SubmitPuzzleResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubmitPuzzleMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListPuzzleThemes lists the themes of the puzzle set with their sizes (themed training, mate in N).
     * </pre>
     */
    default void listPuzzleThemes(chess.v1.Chess.ListPuzzleThemesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ListPuzzleThemesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPuzzleThemesMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListWorksheetPuzzles picks the puzzles of a printable worksheet (up to 120 in all, in one or more versions) without
     * opening an attempt. It is read-only: RecordWorksheet marks what was printed.
     * </pre>
     */
    default void listWorksheetPuzzles(chess.v1.Chess.ListWorksheetPuzzlesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ListWorksheetPuzzlesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListWorksheetPuzzlesMethod(), responseObserver);
    }

    /**
     * <pre>
     * RecordWorksheet remembers that the puzzles were printed, so a later worksheet with skip_printed leaves them out.
     * </pre>
     */
    default void recordWorksheet(chess.v1.Chess.RecordWorksheetRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.RecordWorksheetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRecordWorksheetMethod(), responseObserver);
    }

    /**
     * <pre>
     * SaveWorksheet keeps a worksheet under a name (a new one, or the one of `id`: a rename or new content).
     * </pre>
     */
    default void saveWorksheet(chess.v1.Chess.SaveWorksheetRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.SaveWorksheetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveWorksheetMethod(), responseObserver);
    }

    /**
     * <pre>
     * ShortenWorksheet stores a list of puzzle ids under a short code (the same ids give the same code), so a QR code stays
     * small however many puzzles the worksheet has. ListWorksheetPuzzles opens it again with `code`.
     * </pre>
     */
    default void shortenWorksheet(chess.v1.Chess.ShortenWorksheetRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ShortenWorksheetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getShortenWorksheetMethod(), responseObserver);
    }

    /**
     */
    default void listWorksheets(chess.v1.Chess.ListWorksheetsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ListWorksheetsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListWorksheetsMethod(), responseObserver);
    }

    /**
     */
    default void deleteWorksheet(chess.v1.Chess.DeleteWorksheetRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.DeleteWorksheetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteWorksheetMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetDailyStatus is the portal widget: today's solved flag and the streak, without the puzzle and without opening an attempt.
     * </pre>
     */
    default void getDailyStatus(chess.v1.Chess.GetDailyStatusRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetDailyStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDailyStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetDaily returns the puzzle of a UTC date (today by default) and the streak of the user.
     * </pre>
     */
    default void getDaily(chess.v1.Chess.GetDailyRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetDailyResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDailyMethod(), responseObserver);
    }

    /**
     * <pre>
     * StartRush opens a timed run (3 minutes, 3 strikes). The server keeps the time: answers after the deadline do not count.
     * </pre>
     */
    default void startRush(chess.v1.Chess.StartRushRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.StartRushResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStartRushMethod(), responseObserver);
    }

    /**
     * <pre>
     * EndRush ends a run now (idempotent) and returns its result.
     * </pre>
     */
    default void endRush(chess.v1.Chess.EndRushRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.EndRushResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEndRushMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetRushStats is the best score and the latest runs of the active profile.
     * </pre>
     */
    default void getRushStats(chess.v1.Chess.GetRushStatsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetRushStatsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRushStatsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service PuzzleService.
   * <pre>
   * PuzzleService: puzzles, the puzzle rating, the daily puzzle and its streak.
   * </pre>
   */
  public static abstract class PuzzleServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return PuzzleServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service PuzzleService.
   * <pre>
   * PuzzleService: puzzles, the puzzle rating, the daily puzzle and its streak.
   * </pre>
   */
  public static final class PuzzleServiceStub
      extends io.grpc.stub.AbstractAsyncStub<PuzzleServiceStub> {
    private PuzzleServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PuzzleServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PuzzleServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * NextPuzzle picks a puzzle for the session kind near the user's puzzle rating.
     * </pre>
     */
    public void nextPuzzle(chess.v1.Chess.NextPuzzleRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.NextPuzzleResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNextPuzzleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SubmitPuzzle checks the moves the user played and updates the rating (once per puzzle) and the review schedule.
     * </pre>
     */
    public void submitPuzzle(chess.v1.Chess.SubmitPuzzleRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.SubmitPuzzleResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSubmitPuzzleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListPuzzleThemes lists the themes of the puzzle set with their sizes (themed training, mate in N).
     * </pre>
     */
    public void listPuzzleThemes(chess.v1.Chess.ListPuzzleThemesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ListPuzzleThemesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPuzzleThemesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListWorksheetPuzzles picks the puzzles of a printable worksheet (up to 120 in all, in one or more versions) without
     * opening an attempt. It is read-only: RecordWorksheet marks what was printed.
     * </pre>
     */
    public void listWorksheetPuzzles(chess.v1.Chess.ListWorksheetPuzzlesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ListWorksheetPuzzlesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListWorksheetPuzzlesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RecordWorksheet remembers that the puzzles were printed, so a later worksheet with skip_printed leaves them out.
     * </pre>
     */
    public void recordWorksheet(chess.v1.Chess.RecordWorksheetRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.RecordWorksheetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRecordWorksheetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SaveWorksheet keeps a worksheet under a name (a new one, or the one of `id`: a rename or new content).
     * </pre>
     */
    public void saveWorksheet(chess.v1.Chess.SaveWorksheetRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.SaveWorksheetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveWorksheetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ShortenWorksheet stores a list of puzzle ids under a short code (the same ids give the same code), so a QR code stays
     * small however many puzzles the worksheet has. ListWorksheetPuzzles opens it again with `code`.
     * </pre>
     */
    public void shortenWorksheet(chess.v1.Chess.ShortenWorksheetRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ShortenWorksheetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getShortenWorksheetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listWorksheets(chess.v1.Chess.ListWorksheetsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ListWorksheetsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListWorksheetsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteWorksheet(chess.v1.Chess.DeleteWorksheetRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.DeleteWorksheetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteWorksheetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetDailyStatus is the portal widget: today's solved flag and the streak, without the puzzle and without opening an attempt.
     * </pre>
     */
    public void getDailyStatus(chess.v1.Chess.GetDailyStatusRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetDailyStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDailyStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetDaily returns the puzzle of a UTC date (today by default) and the streak of the user.
     * </pre>
     */
    public void getDaily(chess.v1.Chess.GetDailyRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetDailyResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDailyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * StartRush opens a timed run (3 minutes, 3 strikes). The server keeps the time: answers after the deadline do not count.
     * </pre>
     */
    public void startRush(chess.v1.Chess.StartRushRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.StartRushResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStartRushMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * EndRush ends a run now (idempotent) and returns its result.
     * </pre>
     */
    public void endRush(chess.v1.Chess.EndRushRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.EndRushResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEndRushMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetRushStats is the best score and the latest runs of the active profile.
     * </pre>
     */
    public void getRushStats(chess.v1.Chess.GetRushStatsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetRushStatsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRushStatsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service PuzzleService.
   * <pre>
   * PuzzleService: puzzles, the puzzle rating, the daily puzzle and its streak.
   * </pre>
   */
  public static final class PuzzleServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<PuzzleServiceBlockingStub> {
    private PuzzleServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PuzzleServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PuzzleServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * NextPuzzle picks a puzzle for the session kind near the user's puzzle rating.
     * </pre>
     */
    public chess.v1.Chess.NextPuzzleResponse nextPuzzle(chess.v1.Chess.NextPuzzleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNextPuzzleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SubmitPuzzle checks the moves the user played and updates the rating (once per puzzle) and the review schedule.
     * </pre>
     */
    public chess.v1.Chess.SubmitPuzzleResponse submitPuzzle(chess.v1.Chess.SubmitPuzzleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSubmitPuzzleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListPuzzleThemes lists the themes of the puzzle set with their sizes (themed training, mate in N).
     * </pre>
     */
    public chess.v1.Chess.ListPuzzleThemesResponse listPuzzleThemes(chess.v1.Chess.ListPuzzleThemesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPuzzleThemesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListWorksheetPuzzles picks the puzzles of a printable worksheet (up to 120 in all, in one or more versions) without
     * opening an attempt. It is read-only: RecordWorksheet marks what was printed.
     * </pre>
     */
    public chess.v1.Chess.ListWorksheetPuzzlesResponse listWorksheetPuzzles(chess.v1.Chess.ListWorksheetPuzzlesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListWorksheetPuzzlesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RecordWorksheet remembers that the puzzles were printed, so a later worksheet with skip_printed leaves them out.
     * </pre>
     */
    public chess.v1.Chess.RecordWorksheetResponse recordWorksheet(chess.v1.Chess.RecordWorksheetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRecordWorksheetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SaveWorksheet keeps a worksheet under a name (a new one, or the one of `id`: a rename or new content).
     * </pre>
     */
    public chess.v1.Chess.SaveWorksheetResponse saveWorksheet(chess.v1.Chess.SaveWorksheetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveWorksheetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ShortenWorksheet stores a list of puzzle ids under a short code (the same ids give the same code), so a QR code stays
     * small however many puzzles the worksheet has. ListWorksheetPuzzles opens it again with `code`.
     * </pre>
     */
    public chess.v1.Chess.ShortenWorksheetResponse shortenWorksheet(chess.v1.Chess.ShortenWorksheetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getShortenWorksheetMethod(), getCallOptions(), request);
    }

    /**
     */
    public chess.v1.Chess.ListWorksheetsResponse listWorksheets(chess.v1.Chess.ListWorksheetsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListWorksheetsMethod(), getCallOptions(), request);
    }

    /**
     */
    public chess.v1.Chess.DeleteWorksheetResponse deleteWorksheet(chess.v1.Chess.DeleteWorksheetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteWorksheetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetDailyStatus is the portal widget: today's solved flag and the streak, without the puzzle and without opening an attempt.
     * </pre>
     */
    public chess.v1.Chess.GetDailyStatusResponse getDailyStatus(chess.v1.Chess.GetDailyStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDailyStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetDaily returns the puzzle of a UTC date (today by default) and the streak of the user.
     * </pre>
     */
    public chess.v1.Chess.GetDailyResponse getDaily(chess.v1.Chess.GetDailyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDailyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * StartRush opens a timed run (3 minutes, 3 strikes). The server keeps the time: answers after the deadline do not count.
     * </pre>
     */
    public chess.v1.Chess.StartRushResponse startRush(chess.v1.Chess.StartRushRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStartRushMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * EndRush ends a run now (idempotent) and returns its result.
     * </pre>
     */
    public chess.v1.Chess.EndRushResponse endRush(chess.v1.Chess.EndRushRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEndRushMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetRushStats is the best score and the latest runs of the active profile.
     * </pre>
     */
    public chess.v1.Chess.GetRushStatsResponse getRushStats(chess.v1.Chess.GetRushStatsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRushStatsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service PuzzleService.
   * <pre>
   * PuzzleService: puzzles, the puzzle rating, the daily puzzle and its streak.
   * </pre>
   */
  public static final class PuzzleServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<PuzzleServiceFutureStub> {
    private PuzzleServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PuzzleServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PuzzleServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * NextPuzzle picks a puzzle for the session kind near the user's puzzle rating.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.NextPuzzleResponse> nextPuzzle(
        chess.v1.Chess.NextPuzzleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNextPuzzleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SubmitPuzzle checks the moves the user played and updates the rating (once per puzzle) and the review schedule.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.SubmitPuzzleResponse> submitPuzzle(
        chess.v1.Chess.SubmitPuzzleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSubmitPuzzleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListPuzzleThemes lists the themes of the puzzle set with their sizes (themed training, mate in N).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.ListPuzzleThemesResponse> listPuzzleThemes(
        chess.v1.Chess.ListPuzzleThemesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPuzzleThemesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListWorksheetPuzzles picks the puzzles of a printable worksheet (up to 120 in all, in one or more versions) without
     * opening an attempt. It is read-only: RecordWorksheet marks what was printed.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.ListWorksheetPuzzlesResponse> listWorksheetPuzzles(
        chess.v1.Chess.ListWorksheetPuzzlesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListWorksheetPuzzlesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RecordWorksheet remembers that the puzzles were printed, so a later worksheet with skip_printed leaves them out.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.RecordWorksheetResponse> recordWorksheet(
        chess.v1.Chess.RecordWorksheetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRecordWorksheetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SaveWorksheet keeps a worksheet under a name (a new one, or the one of `id`: a rename or new content).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.SaveWorksheetResponse> saveWorksheet(
        chess.v1.Chess.SaveWorksheetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveWorksheetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ShortenWorksheet stores a list of puzzle ids under a short code (the same ids give the same code), so a QR code stays
     * small however many puzzles the worksheet has. ListWorksheetPuzzles opens it again with `code`.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.ShortenWorksheetResponse> shortenWorksheet(
        chess.v1.Chess.ShortenWorksheetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getShortenWorksheetMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.ListWorksheetsResponse> listWorksheets(
        chess.v1.Chess.ListWorksheetsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListWorksheetsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.DeleteWorksheetResponse> deleteWorksheet(
        chess.v1.Chess.DeleteWorksheetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteWorksheetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetDailyStatus is the portal widget: today's solved flag and the streak, without the puzzle and without opening an attempt.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.GetDailyStatusResponse> getDailyStatus(
        chess.v1.Chess.GetDailyStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDailyStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetDaily returns the puzzle of a UTC date (today by default) and the streak of the user.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.GetDailyResponse> getDaily(
        chess.v1.Chess.GetDailyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDailyMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * StartRush opens a timed run (3 minutes, 3 strikes). The server keeps the time: answers after the deadline do not count.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.StartRushResponse> startRush(
        chess.v1.Chess.StartRushRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStartRushMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * EndRush ends a run now (idempotent) and returns its result.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.EndRushResponse> endRush(
        chess.v1.Chess.EndRushRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEndRushMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetRushStats is the best score and the latest runs of the active profile.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.GetRushStatsResponse> getRushStats(
        chess.v1.Chess.GetRushStatsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRushStatsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_NEXT_PUZZLE = 0;
  private static final int METHODID_SUBMIT_PUZZLE = 1;
  private static final int METHODID_LIST_PUZZLE_THEMES = 2;
  private static final int METHODID_LIST_WORKSHEET_PUZZLES = 3;
  private static final int METHODID_RECORD_WORKSHEET = 4;
  private static final int METHODID_SAVE_WORKSHEET = 5;
  private static final int METHODID_SHORTEN_WORKSHEET = 6;
  private static final int METHODID_LIST_WORKSHEETS = 7;
  private static final int METHODID_DELETE_WORKSHEET = 8;
  private static final int METHODID_GET_DAILY_STATUS = 9;
  private static final int METHODID_GET_DAILY = 10;
  private static final int METHODID_START_RUSH = 11;
  private static final int METHODID_END_RUSH = 12;
  private static final int METHODID_GET_RUSH_STATS = 13;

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
        case METHODID_NEXT_PUZZLE:
          serviceImpl.nextPuzzle((chess.v1.Chess.NextPuzzleRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.NextPuzzleResponse>) responseObserver);
          break;
        case METHODID_SUBMIT_PUZZLE:
          serviceImpl.submitPuzzle((chess.v1.Chess.SubmitPuzzleRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.SubmitPuzzleResponse>) responseObserver);
          break;
        case METHODID_LIST_PUZZLE_THEMES:
          serviceImpl.listPuzzleThemes((chess.v1.Chess.ListPuzzleThemesRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.ListPuzzleThemesResponse>) responseObserver);
          break;
        case METHODID_LIST_WORKSHEET_PUZZLES:
          serviceImpl.listWorksheetPuzzles((chess.v1.Chess.ListWorksheetPuzzlesRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.ListWorksheetPuzzlesResponse>) responseObserver);
          break;
        case METHODID_RECORD_WORKSHEET:
          serviceImpl.recordWorksheet((chess.v1.Chess.RecordWorksheetRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.RecordWorksheetResponse>) responseObserver);
          break;
        case METHODID_SAVE_WORKSHEET:
          serviceImpl.saveWorksheet((chess.v1.Chess.SaveWorksheetRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.SaveWorksheetResponse>) responseObserver);
          break;
        case METHODID_SHORTEN_WORKSHEET:
          serviceImpl.shortenWorksheet((chess.v1.Chess.ShortenWorksheetRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.ShortenWorksheetResponse>) responseObserver);
          break;
        case METHODID_LIST_WORKSHEETS:
          serviceImpl.listWorksheets((chess.v1.Chess.ListWorksheetsRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.ListWorksheetsResponse>) responseObserver);
          break;
        case METHODID_DELETE_WORKSHEET:
          serviceImpl.deleteWorksheet((chess.v1.Chess.DeleteWorksheetRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.DeleteWorksheetResponse>) responseObserver);
          break;
        case METHODID_GET_DAILY_STATUS:
          serviceImpl.getDailyStatus((chess.v1.Chess.GetDailyStatusRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.GetDailyStatusResponse>) responseObserver);
          break;
        case METHODID_GET_DAILY:
          serviceImpl.getDaily((chess.v1.Chess.GetDailyRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.GetDailyResponse>) responseObserver);
          break;
        case METHODID_START_RUSH:
          serviceImpl.startRush((chess.v1.Chess.StartRushRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.StartRushResponse>) responseObserver);
          break;
        case METHODID_END_RUSH:
          serviceImpl.endRush((chess.v1.Chess.EndRushRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.EndRushResponse>) responseObserver);
          break;
        case METHODID_GET_RUSH_STATS:
          serviceImpl.getRushStats((chess.v1.Chess.GetRushStatsRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.GetRushStatsResponse>) responseObserver);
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
          getNextPuzzleMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.NextPuzzleRequest,
              chess.v1.Chess.NextPuzzleResponse>(
                service, METHODID_NEXT_PUZZLE)))
        .addMethod(
          getSubmitPuzzleMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.SubmitPuzzleRequest,
              chess.v1.Chess.SubmitPuzzleResponse>(
                service, METHODID_SUBMIT_PUZZLE)))
        .addMethod(
          getListPuzzleThemesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.ListPuzzleThemesRequest,
              chess.v1.Chess.ListPuzzleThemesResponse>(
                service, METHODID_LIST_PUZZLE_THEMES)))
        .addMethod(
          getListWorksheetPuzzlesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.ListWorksheetPuzzlesRequest,
              chess.v1.Chess.ListWorksheetPuzzlesResponse>(
                service, METHODID_LIST_WORKSHEET_PUZZLES)))
        .addMethod(
          getRecordWorksheetMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.RecordWorksheetRequest,
              chess.v1.Chess.RecordWorksheetResponse>(
                service, METHODID_RECORD_WORKSHEET)))
        .addMethod(
          getSaveWorksheetMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.SaveWorksheetRequest,
              chess.v1.Chess.SaveWorksheetResponse>(
                service, METHODID_SAVE_WORKSHEET)))
        .addMethod(
          getShortenWorksheetMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.ShortenWorksheetRequest,
              chess.v1.Chess.ShortenWorksheetResponse>(
                service, METHODID_SHORTEN_WORKSHEET)))
        .addMethod(
          getListWorksheetsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.ListWorksheetsRequest,
              chess.v1.Chess.ListWorksheetsResponse>(
                service, METHODID_LIST_WORKSHEETS)))
        .addMethod(
          getDeleteWorksheetMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.DeleteWorksheetRequest,
              chess.v1.Chess.DeleteWorksheetResponse>(
                service, METHODID_DELETE_WORKSHEET)))
        .addMethod(
          getGetDailyStatusMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.GetDailyStatusRequest,
              chess.v1.Chess.GetDailyStatusResponse>(
                service, METHODID_GET_DAILY_STATUS)))
        .addMethod(
          getGetDailyMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.GetDailyRequest,
              chess.v1.Chess.GetDailyResponse>(
                service, METHODID_GET_DAILY)))
        .addMethod(
          getStartRushMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.StartRushRequest,
              chess.v1.Chess.StartRushResponse>(
                service, METHODID_START_RUSH)))
        .addMethod(
          getEndRushMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.EndRushRequest,
              chess.v1.Chess.EndRushResponse>(
                service, METHODID_END_RUSH)))
        .addMethod(
          getGetRushStatsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.GetRushStatsRequest,
              chess.v1.Chess.GetRushStatsResponse>(
                service, METHODID_GET_RUSH_STATS)))
        .build();
  }

  private static abstract class PuzzleServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PuzzleServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return chess.v1.Chess.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PuzzleService");
    }
  }

  private static final class PuzzleServiceFileDescriptorSupplier
      extends PuzzleServiceBaseDescriptorSupplier {
    PuzzleServiceFileDescriptorSupplier() {}
  }

  private static final class PuzzleServiceMethodDescriptorSupplier
      extends PuzzleServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    PuzzleServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (PuzzleServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PuzzleServiceFileDescriptorSupplier())
              .addMethod(getNextPuzzleMethod())
              .addMethod(getSubmitPuzzleMethod())
              .addMethod(getListPuzzleThemesMethod())
              .addMethod(getListWorksheetPuzzlesMethod())
              .addMethod(getRecordWorksheetMethod())
              .addMethod(getSaveWorksheetMethod())
              .addMethod(getShortenWorksheetMethod())
              .addMethod(getListWorksheetsMethod())
              .addMethod(getDeleteWorksheetMethod())
              .addMethod(getGetDailyStatusMethod())
              .addMethod(getGetDailyMethod())
              .addMethod(getStartRushMethod())
              .addMethod(getEndRushMethod())
              .addMethod(getGetRushStatsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
