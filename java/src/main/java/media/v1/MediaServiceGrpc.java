package media.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * MediaService streams and inspects the video and audio files of the media library with FFmpeg. The library is a
 * directory of the host that people fill by hand; every path of a request is relative to it and can not leave it.
 * gRPC only controls: the playlist, the segments, the images and the subtitles themselves are served by the HTTP
 * port of the service under signed URLs of a short life (the url fields below). A browser plays them directly.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: media/v1/media.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MediaServiceGrpc {

  private MediaServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "media.v1.MediaService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<media.v1.Media.ListFilesRequest,
      media.v1.Media.ListFilesResponse> getListFilesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListFiles",
      requestType = media.v1.Media.ListFilesRequest.class,
      responseType = media.v1.Media.ListFilesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<media.v1.Media.ListFilesRequest,
      media.v1.Media.ListFilesResponse> getListFilesMethod() {
    io.grpc.MethodDescriptor<media.v1.Media.ListFilesRequest, media.v1.Media.ListFilesResponse> getListFilesMethod;
    if ((getListFilesMethod = MediaServiceGrpc.getListFilesMethod) == null) {
      synchronized (MediaServiceGrpc.class) {
        if ((getListFilesMethod = MediaServiceGrpc.getListFilesMethod) == null) {
          MediaServiceGrpc.getListFilesMethod = getListFilesMethod =
              io.grpc.MethodDescriptor.<media.v1.Media.ListFilesRequest, media.v1.Media.ListFilesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListFiles"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.ListFilesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.ListFilesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MediaServiceMethodDescriptorSupplier("ListFiles"))
              .build();
        }
      }
    }
    return getListFilesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<media.v1.Media.GetCapabilitiesRequest,
      media.v1.Media.GetCapabilitiesResponse> getGetCapabilitiesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCapabilities",
      requestType = media.v1.Media.GetCapabilitiesRequest.class,
      responseType = media.v1.Media.GetCapabilitiesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<media.v1.Media.GetCapabilitiesRequest,
      media.v1.Media.GetCapabilitiesResponse> getGetCapabilitiesMethod() {
    io.grpc.MethodDescriptor<media.v1.Media.GetCapabilitiesRequest, media.v1.Media.GetCapabilitiesResponse> getGetCapabilitiesMethod;
    if ((getGetCapabilitiesMethod = MediaServiceGrpc.getGetCapabilitiesMethod) == null) {
      synchronized (MediaServiceGrpc.class) {
        if ((getGetCapabilitiesMethod = MediaServiceGrpc.getGetCapabilitiesMethod) == null) {
          MediaServiceGrpc.getGetCapabilitiesMethod = getGetCapabilitiesMethod =
              io.grpc.MethodDescriptor.<media.v1.Media.GetCapabilitiesRequest, media.v1.Media.GetCapabilitiesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCapabilities"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.GetCapabilitiesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.GetCapabilitiesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MediaServiceMethodDescriptorSupplier("GetCapabilities"))
              .build();
        }
      }
    }
    return getGetCapabilitiesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<media.v1.Media.ProbeFileRequest,
      media.v1.Media.ProbeFileResponse> getProbeFileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ProbeFile",
      requestType = media.v1.Media.ProbeFileRequest.class,
      responseType = media.v1.Media.ProbeFileResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<media.v1.Media.ProbeFileRequest,
      media.v1.Media.ProbeFileResponse> getProbeFileMethod() {
    io.grpc.MethodDescriptor<media.v1.Media.ProbeFileRequest, media.v1.Media.ProbeFileResponse> getProbeFileMethod;
    if ((getProbeFileMethod = MediaServiceGrpc.getProbeFileMethod) == null) {
      synchronized (MediaServiceGrpc.class) {
        if ((getProbeFileMethod = MediaServiceGrpc.getProbeFileMethod) == null) {
          MediaServiceGrpc.getProbeFileMethod = getProbeFileMethod =
              io.grpc.MethodDescriptor.<media.v1.Media.ProbeFileRequest, media.v1.Media.ProbeFileResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ProbeFile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.ProbeFileRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.ProbeFileResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MediaServiceMethodDescriptorSupplier("ProbeFile"))
              .build();
        }
      }
    }
    return getProbeFileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<media.v1.Media.CreateStreamRequest,
      media.v1.Media.CreateStreamResponse> getCreateStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateStream",
      requestType = media.v1.Media.CreateStreamRequest.class,
      responseType = media.v1.Media.CreateStreamResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<media.v1.Media.CreateStreamRequest,
      media.v1.Media.CreateStreamResponse> getCreateStreamMethod() {
    io.grpc.MethodDescriptor<media.v1.Media.CreateStreamRequest, media.v1.Media.CreateStreamResponse> getCreateStreamMethod;
    if ((getCreateStreamMethod = MediaServiceGrpc.getCreateStreamMethod) == null) {
      synchronized (MediaServiceGrpc.class) {
        if ((getCreateStreamMethod = MediaServiceGrpc.getCreateStreamMethod) == null) {
          MediaServiceGrpc.getCreateStreamMethod = getCreateStreamMethod =
              io.grpc.MethodDescriptor.<media.v1.Media.CreateStreamRequest, media.v1.Media.CreateStreamResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.CreateStreamRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.CreateStreamResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MediaServiceMethodDescriptorSupplier("CreateStream"))
              .build();
        }
      }
    }
    return getCreateStreamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<media.v1.Media.PrepareStreamRequest,
      media.v1.Media.PrepareStreamResponse> getPrepareStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PrepareStream",
      requestType = media.v1.Media.PrepareStreamRequest.class,
      responseType = media.v1.Media.PrepareStreamResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<media.v1.Media.PrepareStreamRequest,
      media.v1.Media.PrepareStreamResponse> getPrepareStreamMethod() {
    io.grpc.MethodDescriptor<media.v1.Media.PrepareStreamRequest, media.v1.Media.PrepareStreamResponse> getPrepareStreamMethod;
    if ((getPrepareStreamMethod = MediaServiceGrpc.getPrepareStreamMethod) == null) {
      synchronized (MediaServiceGrpc.class) {
        if ((getPrepareStreamMethod = MediaServiceGrpc.getPrepareStreamMethod) == null) {
          MediaServiceGrpc.getPrepareStreamMethod = getPrepareStreamMethod =
              io.grpc.MethodDescriptor.<media.v1.Media.PrepareStreamRequest, media.v1.Media.PrepareStreamResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PrepareStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.PrepareStreamRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.PrepareStreamResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MediaServiceMethodDescriptorSupplier("PrepareStream"))
              .build();
        }
      }
    }
    return getPrepareStreamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<media.v1.Media.CloseStreamRequest,
      media.v1.Media.CloseStreamResponse> getCloseStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CloseStream",
      requestType = media.v1.Media.CloseStreamRequest.class,
      responseType = media.v1.Media.CloseStreamResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<media.v1.Media.CloseStreamRequest,
      media.v1.Media.CloseStreamResponse> getCloseStreamMethod() {
    io.grpc.MethodDescriptor<media.v1.Media.CloseStreamRequest, media.v1.Media.CloseStreamResponse> getCloseStreamMethod;
    if ((getCloseStreamMethod = MediaServiceGrpc.getCloseStreamMethod) == null) {
      synchronized (MediaServiceGrpc.class) {
        if ((getCloseStreamMethod = MediaServiceGrpc.getCloseStreamMethod) == null) {
          MediaServiceGrpc.getCloseStreamMethod = getCloseStreamMethod =
              io.grpc.MethodDescriptor.<media.v1.Media.CloseStreamRequest, media.v1.Media.CloseStreamResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CloseStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.CloseStreamRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.CloseStreamResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MediaServiceMethodDescriptorSupplier("CloseStream"))
              .build();
        }
      }
    }
    return getCloseStreamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<media.v1.Media.GetThumbnailRequest,
      media.v1.Media.GetThumbnailResponse> getGetThumbnailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetThumbnail",
      requestType = media.v1.Media.GetThumbnailRequest.class,
      responseType = media.v1.Media.GetThumbnailResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<media.v1.Media.GetThumbnailRequest,
      media.v1.Media.GetThumbnailResponse> getGetThumbnailMethod() {
    io.grpc.MethodDescriptor<media.v1.Media.GetThumbnailRequest, media.v1.Media.GetThumbnailResponse> getGetThumbnailMethod;
    if ((getGetThumbnailMethod = MediaServiceGrpc.getGetThumbnailMethod) == null) {
      synchronized (MediaServiceGrpc.class) {
        if ((getGetThumbnailMethod = MediaServiceGrpc.getGetThumbnailMethod) == null) {
          MediaServiceGrpc.getGetThumbnailMethod = getGetThumbnailMethod =
              io.grpc.MethodDescriptor.<media.v1.Media.GetThumbnailRequest, media.v1.Media.GetThumbnailResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetThumbnail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.GetThumbnailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.GetThumbnailResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MediaServiceMethodDescriptorSupplier("GetThumbnail"))
              .build();
        }
      }
    }
    return getGetThumbnailMethod;
  }

  private static volatile io.grpc.MethodDescriptor<media.v1.Media.ExtractFramesRequest,
      media.v1.Media.ExtractFramesResponse> getExtractFramesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExtractFrames",
      requestType = media.v1.Media.ExtractFramesRequest.class,
      responseType = media.v1.Media.ExtractFramesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<media.v1.Media.ExtractFramesRequest,
      media.v1.Media.ExtractFramesResponse> getExtractFramesMethod() {
    io.grpc.MethodDescriptor<media.v1.Media.ExtractFramesRequest, media.v1.Media.ExtractFramesResponse> getExtractFramesMethod;
    if ((getExtractFramesMethod = MediaServiceGrpc.getExtractFramesMethod) == null) {
      synchronized (MediaServiceGrpc.class) {
        if ((getExtractFramesMethod = MediaServiceGrpc.getExtractFramesMethod) == null) {
          MediaServiceGrpc.getExtractFramesMethod = getExtractFramesMethod =
              io.grpc.MethodDescriptor.<media.v1.Media.ExtractFramesRequest, media.v1.Media.ExtractFramesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExtractFrames"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.ExtractFramesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.ExtractFramesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MediaServiceMethodDescriptorSupplier("ExtractFrames"))
              .build();
        }
      }
    }
    return getExtractFramesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<media.v1.Media.SampleAudioRequest,
      media.v1.Media.SampleAudioResponse> getSampleAudioMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SampleAudio",
      requestType = media.v1.Media.SampleAudioRequest.class,
      responseType = media.v1.Media.SampleAudioResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<media.v1.Media.SampleAudioRequest,
      media.v1.Media.SampleAudioResponse> getSampleAudioMethod() {
    io.grpc.MethodDescriptor<media.v1.Media.SampleAudioRequest, media.v1.Media.SampleAudioResponse> getSampleAudioMethod;
    if ((getSampleAudioMethod = MediaServiceGrpc.getSampleAudioMethod) == null) {
      synchronized (MediaServiceGrpc.class) {
        if ((getSampleAudioMethod = MediaServiceGrpc.getSampleAudioMethod) == null) {
          MediaServiceGrpc.getSampleAudioMethod = getSampleAudioMethod =
              io.grpc.MethodDescriptor.<media.v1.Media.SampleAudioRequest, media.v1.Media.SampleAudioResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SampleAudio"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.SampleAudioRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.SampleAudioResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MediaServiceMethodDescriptorSupplier("SampleAudio"))
              .build();
        }
      }
    }
    return getSampleAudioMethod;
  }

  private static volatile io.grpc.MethodDescriptor<media.v1.Media.ListSubtitlesRequest,
      media.v1.Media.ListSubtitlesResponse> getListSubtitlesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListSubtitles",
      requestType = media.v1.Media.ListSubtitlesRequest.class,
      responseType = media.v1.Media.ListSubtitlesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<media.v1.Media.ListSubtitlesRequest,
      media.v1.Media.ListSubtitlesResponse> getListSubtitlesMethod() {
    io.grpc.MethodDescriptor<media.v1.Media.ListSubtitlesRequest, media.v1.Media.ListSubtitlesResponse> getListSubtitlesMethod;
    if ((getListSubtitlesMethod = MediaServiceGrpc.getListSubtitlesMethod) == null) {
      synchronized (MediaServiceGrpc.class) {
        if ((getListSubtitlesMethod = MediaServiceGrpc.getListSubtitlesMethod) == null) {
          MediaServiceGrpc.getListSubtitlesMethod = getListSubtitlesMethod =
              io.grpc.MethodDescriptor.<media.v1.Media.ListSubtitlesRequest, media.v1.Media.ListSubtitlesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListSubtitles"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.ListSubtitlesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.ListSubtitlesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MediaServiceMethodDescriptorSupplier("ListSubtitles"))
              .build();
        }
      }
    }
    return getListSubtitlesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<media.v1.Media.GetSubtitleRequest,
      media.v1.Media.GetSubtitleResponse> getGetSubtitleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSubtitle",
      requestType = media.v1.Media.GetSubtitleRequest.class,
      responseType = media.v1.Media.GetSubtitleResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<media.v1.Media.GetSubtitleRequest,
      media.v1.Media.GetSubtitleResponse> getGetSubtitleMethod() {
    io.grpc.MethodDescriptor<media.v1.Media.GetSubtitleRequest, media.v1.Media.GetSubtitleResponse> getGetSubtitleMethod;
    if ((getGetSubtitleMethod = MediaServiceGrpc.getGetSubtitleMethod) == null) {
      synchronized (MediaServiceGrpc.class) {
        if ((getGetSubtitleMethod = MediaServiceGrpc.getGetSubtitleMethod) == null) {
          MediaServiceGrpc.getGetSubtitleMethod = getGetSubtitleMethod =
              io.grpc.MethodDescriptor.<media.v1.Media.GetSubtitleRequest, media.v1.Media.GetSubtitleResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSubtitle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.GetSubtitleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  media.v1.Media.GetSubtitleResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MediaServiceMethodDescriptorSupplier("GetSubtitle"))
              .build();
        }
      }
    }
    return getGetSubtitleMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MediaServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MediaServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MediaServiceStub>() {
        @java.lang.Override
        public MediaServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MediaServiceStub(channel, callOptions);
        }
      };
    return MediaServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MediaServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MediaServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MediaServiceBlockingStub>() {
        @java.lang.Override
        public MediaServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MediaServiceBlockingStub(channel, callOptions);
        }
      };
    return MediaServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MediaServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MediaServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MediaServiceFutureStub>() {
        @java.lang.Override
        public MediaServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MediaServiceFutureStub(channel, callOptions);
        }
      };
    return MediaServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * MediaService streams and inspects the video and audio files of the media library with FFmpeg. The library is a
   * directory of the host that people fill by hand; every path of a request is relative to it and can not leave it.
   * gRPC only controls: the playlist, the segments, the images and the subtitles themselves are served by the HTTP
   * port of the service under signed URLs of a short life (the url fields below). A browser plays them directly.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * ListFiles lists a directory of the library (directories first, then files by name). Permission: media:file:read.
     * </pre>
     */
    default void listFiles(media.v1.Media.ListFilesRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.ListFilesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListFilesMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetCapabilities tells what this server can do, which depends on the FFmpeg and the fonts it runs with: a client hides
     * the options it can not use. Permission: media:file:read.
     * </pre>
     */
    default void getCapabilities(media.v1.Media.GetCapabilitiesRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.GetCapabilitiesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCapabilitiesMethod(), responseObserver);
    }

    /**
     * <pre>
     * ProbeFile reads the container and the streams of a file with ffprobe, and lists the renditions it can be
     * streamed in. Permission: media:file:read.
     * </pre>
     */
    default void probeFile(media.v1.Media.ProbeFileRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.ProbeFileResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getProbeFileMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateStream opens an HLS session of a file, or returns the live one with the same spec of the same user (a session
     * warmed by PrepareStream). It returns at once: the segments are made while the player asks for them.
     * Permission: media:stream:create.
     * </pre>
     */
    default void createStream(media.v1.Media.CreateStreamRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.CreateStreamResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateStreamMethod(), responseObserver);
    }

    /**
     * <pre>
     * PrepareStream is the pre-request: it opens (or reuses) the session and makes FFmpeg produce the segments
     * from position_ms before the player asks for them. With wait it returns when the first segments are ready.
     * Call it when a file is opened and when the user is about to seek. Permission: media:stream:create.
     * </pre>
     */
    default void prepareStream(media.v1.Media.PrepareStreamRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.PrepareStreamResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPrepareStreamMethod(), responseObserver);
    }

    /**
     * <pre>
     * CloseStream stops the FFmpeg process of a session and deletes its segments. Permission: media:stream:create.
     * </pre>
     */
    default void closeStream(media.v1.Media.CloseStreamRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.CloseStreamResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCloseStreamMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetThumbnail makes one image of a video at a time, or a sprite sheet of the whole video (the preview under the
     * timeline). Permission: media:frame:read.
     * </pre>
     */
    default void getThumbnail(media.v1.Media.GetThumbnailRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.GetThumbnailResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetThumbnailMethod(), responseObserver);
    }

    /**
     * <pre>
     * ExtractFrames makes one still image per requested time. Permission: media:frame:read.
     * </pre>
     */
    default void extractFrames(media.v1.Media.ExtractFramesRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.ExtractFramesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExtractFramesMethod(), responseObserver);
    }

    /**
     * <pre>
     * SampleAudio cuts a clip of the audio of a file, or computes the peaks of its waveform. Permission: media:audio:read.
     * </pre>
     */
    default void sampleAudio(media.v1.Media.SampleAudioRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.SampleAudioResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSampleAudioMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListSubtitles lists the subtitle streams of a file and the sidecar files next to it. Permission: media:subtitle:read.
     * </pre>
     */
    default void listSubtitles(media.v1.Media.ListSubtitlesRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.ListSubtitlesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListSubtitlesMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetSubtitle converts a subtitle track to WebVTT and returns its URL. Permission: media:subtitle:read.
     * </pre>
     */
    default void getSubtitle(media.v1.Media.GetSubtitleRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.GetSubtitleResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSubtitleMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service MediaService.
   * <pre>
   * MediaService streams and inspects the video and audio files of the media library with FFmpeg. The library is a
   * directory of the host that people fill by hand; every path of a request is relative to it and can not leave it.
   * gRPC only controls: the playlist, the segments, the images and the subtitles themselves are served by the HTTP
   * port of the service under signed URLs of a short life (the url fields below). A browser plays them directly.
   * </pre>
   */
  public static abstract class MediaServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return MediaServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service MediaService.
   * <pre>
   * MediaService streams and inspects the video and audio files of the media library with FFmpeg. The library is a
   * directory of the host that people fill by hand; every path of a request is relative to it and can not leave it.
   * gRPC only controls: the playlist, the segments, the images and the subtitles themselves are served by the HTTP
   * port of the service under signed URLs of a short life (the url fields below). A browser plays them directly.
   * </pre>
   */
  public static final class MediaServiceStub
      extends io.grpc.stub.AbstractAsyncStub<MediaServiceStub> {
    private MediaServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MediaServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MediaServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListFiles lists a directory of the library (directories first, then files by name). Permission: media:file:read.
     * </pre>
     */
    public void listFiles(media.v1.Media.ListFilesRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.ListFilesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListFilesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetCapabilities tells what this server can do, which depends on the FFmpeg and the fonts it runs with: a client hides
     * the options it can not use. Permission: media:file:read.
     * </pre>
     */
    public void getCapabilities(media.v1.Media.GetCapabilitiesRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.GetCapabilitiesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCapabilitiesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ProbeFile reads the container and the streams of a file with ffprobe, and lists the renditions it can be
     * streamed in. Permission: media:file:read.
     * </pre>
     */
    public void probeFile(media.v1.Media.ProbeFileRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.ProbeFileResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getProbeFileMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateStream opens an HLS session of a file, or returns the live one with the same spec of the same user (a session
     * warmed by PrepareStream). It returns at once: the segments are made while the player asks for them.
     * Permission: media:stream:create.
     * </pre>
     */
    public void createStream(media.v1.Media.CreateStreamRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.CreateStreamResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateStreamMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PrepareStream is the pre-request: it opens (or reuses) the session and makes FFmpeg produce the segments
     * from position_ms before the player asks for them. With wait it returns when the first segments are ready.
     * Call it when a file is opened and when the user is about to seek. Permission: media:stream:create.
     * </pre>
     */
    public void prepareStream(media.v1.Media.PrepareStreamRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.PrepareStreamResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPrepareStreamMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CloseStream stops the FFmpeg process of a session and deletes its segments. Permission: media:stream:create.
     * </pre>
     */
    public void closeStream(media.v1.Media.CloseStreamRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.CloseStreamResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCloseStreamMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetThumbnail makes one image of a video at a time, or a sprite sheet of the whole video (the preview under the
     * timeline). Permission: media:frame:read.
     * </pre>
     */
    public void getThumbnail(media.v1.Media.GetThumbnailRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.GetThumbnailResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetThumbnailMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ExtractFrames makes one still image per requested time. Permission: media:frame:read.
     * </pre>
     */
    public void extractFrames(media.v1.Media.ExtractFramesRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.ExtractFramesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExtractFramesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SampleAudio cuts a clip of the audio of a file, or computes the peaks of its waveform. Permission: media:audio:read.
     * </pre>
     */
    public void sampleAudio(media.v1.Media.SampleAudioRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.SampleAudioResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSampleAudioMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListSubtitles lists the subtitle streams of a file and the sidecar files next to it. Permission: media:subtitle:read.
     * </pre>
     */
    public void listSubtitles(media.v1.Media.ListSubtitlesRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.ListSubtitlesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListSubtitlesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetSubtitle converts a subtitle track to WebVTT and returns its URL. Permission: media:subtitle:read.
     * </pre>
     */
    public void getSubtitle(media.v1.Media.GetSubtitleRequest request,
        io.grpc.stub.StreamObserver<media.v1.Media.GetSubtitleResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSubtitleMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service MediaService.
   * <pre>
   * MediaService streams and inspects the video and audio files of the media library with FFmpeg. The library is a
   * directory of the host that people fill by hand; every path of a request is relative to it and can not leave it.
   * gRPC only controls: the playlist, the segments, the images and the subtitles themselves are served by the HTTP
   * port of the service under signed URLs of a short life (the url fields below). A browser plays them directly.
   * </pre>
   */
  public static final class MediaServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<MediaServiceBlockingStub> {
    private MediaServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MediaServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MediaServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListFiles lists a directory of the library (directories first, then files by name). Permission: media:file:read.
     * </pre>
     */
    public media.v1.Media.ListFilesResponse listFiles(media.v1.Media.ListFilesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListFilesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetCapabilities tells what this server can do, which depends on the FFmpeg and the fonts it runs with: a client hides
     * the options it can not use. Permission: media:file:read.
     * </pre>
     */
    public media.v1.Media.GetCapabilitiesResponse getCapabilities(media.v1.Media.GetCapabilitiesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCapabilitiesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ProbeFile reads the container and the streams of a file with ffprobe, and lists the renditions it can be
     * streamed in. Permission: media:file:read.
     * </pre>
     */
    public media.v1.Media.ProbeFileResponse probeFile(media.v1.Media.ProbeFileRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getProbeFileMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateStream opens an HLS session of a file, or returns the live one with the same spec of the same user (a session
     * warmed by PrepareStream). It returns at once: the segments are made while the player asks for them.
     * Permission: media:stream:create.
     * </pre>
     */
    public media.v1.Media.CreateStreamResponse createStream(media.v1.Media.CreateStreamRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateStreamMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PrepareStream is the pre-request: it opens (or reuses) the session and makes FFmpeg produce the segments
     * from position_ms before the player asks for them. With wait it returns when the first segments are ready.
     * Call it when a file is opened and when the user is about to seek. Permission: media:stream:create.
     * </pre>
     */
    public media.v1.Media.PrepareStreamResponse prepareStream(media.v1.Media.PrepareStreamRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPrepareStreamMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CloseStream stops the FFmpeg process of a session and deletes its segments. Permission: media:stream:create.
     * </pre>
     */
    public media.v1.Media.CloseStreamResponse closeStream(media.v1.Media.CloseStreamRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCloseStreamMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetThumbnail makes one image of a video at a time, or a sprite sheet of the whole video (the preview under the
     * timeline). Permission: media:frame:read.
     * </pre>
     */
    public media.v1.Media.GetThumbnailResponse getThumbnail(media.v1.Media.GetThumbnailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetThumbnailMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ExtractFrames makes one still image per requested time. Permission: media:frame:read.
     * </pre>
     */
    public media.v1.Media.ExtractFramesResponse extractFrames(media.v1.Media.ExtractFramesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExtractFramesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SampleAudio cuts a clip of the audio of a file, or computes the peaks of its waveform. Permission: media:audio:read.
     * </pre>
     */
    public media.v1.Media.SampleAudioResponse sampleAudio(media.v1.Media.SampleAudioRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSampleAudioMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListSubtitles lists the subtitle streams of a file and the sidecar files next to it. Permission: media:subtitle:read.
     * </pre>
     */
    public media.v1.Media.ListSubtitlesResponse listSubtitles(media.v1.Media.ListSubtitlesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListSubtitlesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetSubtitle converts a subtitle track to WebVTT and returns its URL. Permission: media:subtitle:read.
     * </pre>
     */
    public media.v1.Media.GetSubtitleResponse getSubtitle(media.v1.Media.GetSubtitleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSubtitleMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service MediaService.
   * <pre>
   * MediaService streams and inspects the video and audio files of the media library with FFmpeg. The library is a
   * directory of the host that people fill by hand; every path of a request is relative to it and can not leave it.
   * gRPC only controls: the playlist, the segments, the images and the subtitles themselves are served by the HTTP
   * port of the service under signed URLs of a short life (the url fields below). A browser plays them directly.
   * </pre>
   */
  public static final class MediaServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<MediaServiceFutureStub> {
    private MediaServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MediaServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MediaServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListFiles lists a directory of the library (directories first, then files by name). Permission: media:file:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<media.v1.Media.ListFilesResponse> listFiles(
        media.v1.Media.ListFilesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListFilesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetCapabilities tells what this server can do, which depends on the FFmpeg and the fonts it runs with: a client hides
     * the options it can not use. Permission: media:file:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<media.v1.Media.GetCapabilitiesResponse> getCapabilities(
        media.v1.Media.GetCapabilitiesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCapabilitiesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ProbeFile reads the container and the streams of a file with ffprobe, and lists the renditions it can be
     * streamed in. Permission: media:file:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<media.v1.Media.ProbeFileResponse> probeFile(
        media.v1.Media.ProbeFileRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getProbeFileMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateStream opens an HLS session of a file, or returns the live one with the same spec of the same user (a session
     * warmed by PrepareStream). It returns at once: the segments are made while the player asks for them.
     * Permission: media:stream:create.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<media.v1.Media.CreateStreamResponse> createStream(
        media.v1.Media.CreateStreamRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateStreamMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PrepareStream is the pre-request: it opens (or reuses) the session and makes FFmpeg produce the segments
     * from position_ms before the player asks for them. With wait it returns when the first segments are ready.
     * Call it when a file is opened and when the user is about to seek. Permission: media:stream:create.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<media.v1.Media.PrepareStreamResponse> prepareStream(
        media.v1.Media.PrepareStreamRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPrepareStreamMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CloseStream stops the FFmpeg process of a session and deletes its segments. Permission: media:stream:create.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<media.v1.Media.CloseStreamResponse> closeStream(
        media.v1.Media.CloseStreamRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCloseStreamMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetThumbnail makes one image of a video at a time, or a sprite sheet of the whole video (the preview under the
     * timeline). Permission: media:frame:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<media.v1.Media.GetThumbnailResponse> getThumbnail(
        media.v1.Media.GetThumbnailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetThumbnailMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ExtractFrames makes one still image per requested time. Permission: media:frame:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<media.v1.Media.ExtractFramesResponse> extractFrames(
        media.v1.Media.ExtractFramesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExtractFramesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SampleAudio cuts a clip of the audio of a file, or computes the peaks of its waveform. Permission: media:audio:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<media.v1.Media.SampleAudioResponse> sampleAudio(
        media.v1.Media.SampleAudioRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSampleAudioMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListSubtitles lists the subtitle streams of a file and the sidecar files next to it. Permission: media:subtitle:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<media.v1.Media.ListSubtitlesResponse> listSubtitles(
        media.v1.Media.ListSubtitlesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListSubtitlesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetSubtitle converts a subtitle track to WebVTT and returns its URL. Permission: media:subtitle:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<media.v1.Media.GetSubtitleResponse> getSubtitle(
        media.v1.Media.GetSubtitleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSubtitleMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_FILES = 0;
  private static final int METHODID_GET_CAPABILITIES = 1;
  private static final int METHODID_PROBE_FILE = 2;
  private static final int METHODID_CREATE_STREAM = 3;
  private static final int METHODID_PREPARE_STREAM = 4;
  private static final int METHODID_CLOSE_STREAM = 5;
  private static final int METHODID_GET_THUMBNAIL = 6;
  private static final int METHODID_EXTRACT_FRAMES = 7;
  private static final int METHODID_SAMPLE_AUDIO = 8;
  private static final int METHODID_LIST_SUBTITLES = 9;
  private static final int METHODID_GET_SUBTITLE = 10;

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
        case METHODID_LIST_FILES:
          serviceImpl.listFiles((media.v1.Media.ListFilesRequest) request,
              (io.grpc.stub.StreamObserver<media.v1.Media.ListFilesResponse>) responseObserver);
          break;
        case METHODID_GET_CAPABILITIES:
          serviceImpl.getCapabilities((media.v1.Media.GetCapabilitiesRequest) request,
              (io.grpc.stub.StreamObserver<media.v1.Media.GetCapabilitiesResponse>) responseObserver);
          break;
        case METHODID_PROBE_FILE:
          serviceImpl.probeFile((media.v1.Media.ProbeFileRequest) request,
              (io.grpc.stub.StreamObserver<media.v1.Media.ProbeFileResponse>) responseObserver);
          break;
        case METHODID_CREATE_STREAM:
          serviceImpl.createStream((media.v1.Media.CreateStreamRequest) request,
              (io.grpc.stub.StreamObserver<media.v1.Media.CreateStreamResponse>) responseObserver);
          break;
        case METHODID_PREPARE_STREAM:
          serviceImpl.prepareStream((media.v1.Media.PrepareStreamRequest) request,
              (io.grpc.stub.StreamObserver<media.v1.Media.PrepareStreamResponse>) responseObserver);
          break;
        case METHODID_CLOSE_STREAM:
          serviceImpl.closeStream((media.v1.Media.CloseStreamRequest) request,
              (io.grpc.stub.StreamObserver<media.v1.Media.CloseStreamResponse>) responseObserver);
          break;
        case METHODID_GET_THUMBNAIL:
          serviceImpl.getThumbnail((media.v1.Media.GetThumbnailRequest) request,
              (io.grpc.stub.StreamObserver<media.v1.Media.GetThumbnailResponse>) responseObserver);
          break;
        case METHODID_EXTRACT_FRAMES:
          serviceImpl.extractFrames((media.v1.Media.ExtractFramesRequest) request,
              (io.grpc.stub.StreamObserver<media.v1.Media.ExtractFramesResponse>) responseObserver);
          break;
        case METHODID_SAMPLE_AUDIO:
          serviceImpl.sampleAudio((media.v1.Media.SampleAudioRequest) request,
              (io.grpc.stub.StreamObserver<media.v1.Media.SampleAudioResponse>) responseObserver);
          break;
        case METHODID_LIST_SUBTITLES:
          serviceImpl.listSubtitles((media.v1.Media.ListSubtitlesRequest) request,
              (io.grpc.stub.StreamObserver<media.v1.Media.ListSubtitlesResponse>) responseObserver);
          break;
        case METHODID_GET_SUBTITLE:
          serviceImpl.getSubtitle((media.v1.Media.GetSubtitleRequest) request,
              (io.grpc.stub.StreamObserver<media.v1.Media.GetSubtitleResponse>) responseObserver);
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
          getListFilesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              media.v1.Media.ListFilesRequest,
              media.v1.Media.ListFilesResponse>(
                service, METHODID_LIST_FILES)))
        .addMethod(
          getGetCapabilitiesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              media.v1.Media.GetCapabilitiesRequest,
              media.v1.Media.GetCapabilitiesResponse>(
                service, METHODID_GET_CAPABILITIES)))
        .addMethod(
          getProbeFileMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              media.v1.Media.ProbeFileRequest,
              media.v1.Media.ProbeFileResponse>(
                service, METHODID_PROBE_FILE)))
        .addMethod(
          getCreateStreamMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              media.v1.Media.CreateStreamRequest,
              media.v1.Media.CreateStreamResponse>(
                service, METHODID_CREATE_STREAM)))
        .addMethod(
          getPrepareStreamMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              media.v1.Media.PrepareStreamRequest,
              media.v1.Media.PrepareStreamResponse>(
                service, METHODID_PREPARE_STREAM)))
        .addMethod(
          getCloseStreamMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              media.v1.Media.CloseStreamRequest,
              media.v1.Media.CloseStreamResponse>(
                service, METHODID_CLOSE_STREAM)))
        .addMethod(
          getGetThumbnailMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              media.v1.Media.GetThumbnailRequest,
              media.v1.Media.GetThumbnailResponse>(
                service, METHODID_GET_THUMBNAIL)))
        .addMethod(
          getExtractFramesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              media.v1.Media.ExtractFramesRequest,
              media.v1.Media.ExtractFramesResponse>(
                service, METHODID_EXTRACT_FRAMES)))
        .addMethod(
          getSampleAudioMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              media.v1.Media.SampleAudioRequest,
              media.v1.Media.SampleAudioResponse>(
                service, METHODID_SAMPLE_AUDIO)))
        .addMethod(
          getListSubtitlesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              media.v1.Media.ListSubtitlesRequest,
              media.v1.Media.ListSubtitlesResponse>(
                service, METHODID_LIST_SUBTITLES)))
        .addMethod(
          getGetSubtitleMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              media.v1.Media.GetSubtitleRequest,
              media.v1.Media.GetSubtitleResponse>(
                service, METHODID_GET_SUBTITLE)))
        .build();
  }

  private static abstract class MediaServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MediaServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return media.v1.Media.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MediaService");
    }
  }

  private static final class MediaServiceFileDescriptorSupplier
      extends MediaServiceBaseDescriptorSupplier {
    MediaServiceFileDescriptorSupplier() {}
  }

  private static final class MediaServiceMethodDescriptorSupplier
      extends MediaServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    MediaServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (MediaServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MediaServiceFileDescriptorSupplier())
              .addMethod(getListFilesMethod())
              .addMethod(getGetCapabilitiesMethod())
              .addMethod(getProbeFileMethod())
              .addMethod(getCreateStreamMethod())
              .addMethod(getPrepareStreamMethod())
              .addMethod(getCloseStreamMethod())
              .addMethod(getGetThumbnailMethod())
              .addMethod(getExtractFramesMethod())
              .addMethod(getSampleAudioMethod())
              .addMethod(getListSubtitlesMethod())
              .addMethod(getGetSubtitleMethod())
              .build();
        }
      }
    }
    return result;
  }
}
