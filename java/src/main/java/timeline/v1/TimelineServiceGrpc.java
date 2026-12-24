package timeline.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * TimelineService keeps the milestones of a life: a person owns timelines, a timeline holds events with notes,
 * photos and documents. A whole timeline, or one event of it, can be shared with a family workspace, with a person
 * (invited by e-mail) or with a public link. Nothing here names a workspace: a timeline belongs to its owner.
 * Who may do what: the owner of a timeline does everything; an editor adds events, changes the events they see and
 * deletes the ones they made; a viewer reads. A caller who may not see a thing gets NOT_FOUND, as if it did not
 * exist. Public links are anonymous: GetPublicResource and DownloadPublicFile take the service token of the gateway.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: timeline/v1/timeline.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TimelineServiceGrpc {

  private TimelineServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "timeline.v1.TimelineService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListTimelinesRequest,
      timeline.v1.TimelineOuterClass.ListTimelinesResponse> getListTimelinesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListTimelines",
      requestType = timeline.v1.TimelineOuterClass.ListTimelinesRequest.class,
      responseType = timeline.v1.TimelineOuterClass.ListTimelinesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListTimelinesRequest,
      timeline.v1.TimelineOuterClass.ListTimelinesResponse> getListTimelinesMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListTimelinesRequest, timeline.v1.TimelineOuterClass.ListTimelinesResponse> getListTimelinesMethod;
    if ((getListTimelinesMethod = TimelineServiceGrpc.getListTimelinesMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getListTimelinesMethod = TimelineServiceGrpc.getListTimelinesMethod) == null) {
          TimelineServiceGrpc.getListTimelinesMethod = getListTimelinesMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.ListTimelinesRequest, timeline.v1.TimelineOuterClass.ListTimelinesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListTimelines"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListTimelinesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListTimelinesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("ListTimelines"))
              .build();
        }
      }
    }
    return getListTimelinesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetTimelineRequest,
      timeline.v1.TimelineOuterClass.GetTimelineResponse> getGetTimelineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTimeline",
      requestType = timeline.v1.TimelineOuterClass.GetTimelineRequest.class,
      responseType = timeline.v1.TimelineOuterClass.GetTimelineResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetTimelineRequest,
      timeline.v1.TimelineOuterClass.GetTimelineResponse> getGetTimelineMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetTimelineRequest, timeline.v1.TimelineOuterClass.GetTimelineResponse> getGetTimelineMethod;
    if ((getGetTimelineMethod = TimelineServiceGrpc.getGetTimelineMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getGetTimelineMethod = TimelineServiceGrpc.getGetTimelineMethod) == null) {
          TimelineServiceGrpc.getGetTimelineMethod = getGetTimelineMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.GetTimelineRequest, timeline.v1.TimelineOuterClass.GetTimelineResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTimeline"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.GetTimelineRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.GetTimelineResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("GetTimeline"))
              .build();
        }
      }
    }
    return getGetTimelineMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreateTimelineRequest,
      timeline.v1.TimelineOuterClass.CreateTimelineResponse> getCreateTimelineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTimeline",
      requestType = timeline.v1.TimelineOuterClass.CreateTimelineRequest.class,
      responseType = timeline.v1.TimelineOuterClass.CreateTimelineResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreateTimelineRequest,
      timeline.v1.TimelineOuterClass.CreateTimelineResponse> getCreateTimelineMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreateTimelineRequest, timeline.v1.TimelineOuterClass.CreateTimelineResponse> getCreateTimelineMethod;
    if ((getCreateTimelineMethod = TimelineServiceGrpc.getCreateTimelineMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getCreateTimelineMethod = TimelineServiceGrpc.getCreateTimelineMethod) == null) {
          TimelineServiceGrpc.getCreateTimelineMethod = getCreateTimelineMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.CreateTimelineRequest, timeline.v1.TimelineOuterClass.CreateTimelineResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTimeline"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.CreateTimelineRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.CreateTimelineResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("CreateTimeline"))
              .build();
        }
      }
    }
    return getCreateTimelineMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.UpdateTimelineRequest,
      timeline.v1.TimelineOuterClass.UpdateTimelineResponse> getUpdateTimelineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTimeline",
      requestType = timeline.v1.TimelineOuterClass.UpdateTimelineRequest.class,
      responseType = timeline.v1.TimelineOuterClass.UpdateTimelineResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.UpdateTimelineRequest,
      timeline.v1.TimelineOuterClass.UpdateTimelineResponse> getUpdateTimelineMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.UpdateTimelineRequest, timeline.v1.TimelineOuterClass.UpdateTimelineResponse> getUpdateTimelineMethod;
    if ((getUpdateTimelineMethod = TimelineServiceGrpc.getUpdateTimelineMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getUpdateTimelineMethod = TimelineServiceGrpc.getUpdateTimelineMethod) == null) {
          TimelineServiceGrpc.getUpdateTimelineMethod = getUpdateTimelineMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.UpdateTimelineRequest, timeline.v1.TimelineOuterClass.UpdateTimelineResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTimeline"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.UpdateTimelineRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.UpdateTimelineResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("UpdateTimeline"))
              .build();
        }
      }
    }
    return getUpdateTimelineMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteTimelineRequest,
      timeline.v1.TimelineOuterClass.DeleteTimelineResponse> getDeleteTimelineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteTimeline",
      requestType = timeline.v1.TimelineOuterClass.DeleteTimelineRequest.class,
      responseType = timeline.v1.TimelineOuterClass.DeleteTimelineResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteTimelineRequest,
      timeline.v1.TimelineOuterClass.DeleteTimelineResponse> getDeleteTimelineMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteTimelineRequest, timeline.v1.TimelineOuterClass.DeleteTimelineResponse> getDeleteTimelineMethod;
    if ((getDeleteTimelineMethod = TimelineServiceGrpc.getDeleteTimelineMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getDeleteTimelineMethod = TimelineServiceGrpc.getDeleteTimelineMethod) == null) {
          TimelineServiceGrpc.getDeleteTimelineMethod = getDeleteTimelineMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.DeleteTimelineRequest, timeline.v1.TimelineOuterClass.DeleteTimelineResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteTimeline"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DeleteTimelineRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DeleteTimelineResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("DeleteTimeline"))
              .build();
        }
      }
    }
    return getDeleteTimelineMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListEventsRequest,
      timeline.v1.TimelineOuterClass.ListEventsResponse> getListEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListEvents",
      requestType = timeline.v1.TimelineOuterClass.ListEventsRequest.class,
      responseType = timeline.v1.TimelineOuterClass.ListEventsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListEventsRequest,
      timeline.v1.TimelineOuterClass.ListEventsResponse> getListEventsMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListEventsRequest, timeline.v1.TimelineOuterClass.ListEventsResponse> getListEventsMethod;
    if ((getListEventsMethod = TimelineServiceGrpc.getListEventsMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getListEventsMethod = TimelineServiceGrpc.getListEventsMethod) == null) {
          TimelineServiceGrpc.getListEventsMethod = getListEventsMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.ListEventsRequest, timeline.v1.TimelineOuterClass.ListEventsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListEventsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("ListEvents"))
              .build();
        }
      }
    }
    return getListEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListTimelineYearsRequest,
      timeline.v1.TimelineOuterClass.ListTimelineYearsResponse> getListTimelineYearsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListTimelineYears",
      requestType = timeline.v1.TimelineOuterClass.ListTimelineYearsRequest.class,
      responseType = timeline.v1.TimelineOuterClass.ListTimelineYearsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListTimelineYearsRequest,
      timeline.v1.TimelineOuterClass.ListTimelineYearsResponse> getListTimelineYearsMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListTimelineYearsRequest, timeline.v1.TimelineOuterClass.ListTimelineYearsResponse> getListTimelineYearsMethod;
    if ((getListTimelineYearsMethod = TimelineServiceGrpc.getListTimelineYearsMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getListTimelineYearsMethod = TimelineServiceGrpc.getListTimelineYearsMethod) == null) {
          TimelineServiceGrpc.getListTimelineYearsMethod = getListTimelineYearsMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.ListTimelineYearsRequest, timeline.v1.TimelineOuterClass.ListTimelineYearsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListTimelineYears"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListTimelineYearsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListTimelineYearsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("ListTimelineYears"))
              .build();
        }
      }
    }
    return getListTimelineYearsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetEventRequest,
      timeline.v1.TimelineOuterClass.GetEventResponse> getGetEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetEvent",
      requestType = timeline.v1.TimelineOuterClass.GetEventRequest.class,
      responseType = timeline.v1.TimelineOuterClass.GetEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetEventRequest,
      timeline.v1.TimelineOuterClass.GetEventResponse> getGetEventMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetEventRequest, timeline.v1.TimelineOuterClass.GetEventResponse> getGetEventMethod;
    if ((getGetEventMethod = TimelineServiceGrpc.getGetEventMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getGetEventMethod = TimelineServiceGrpc.getGetEventMethod) == null) {
          TimelineServiceGrpc.getGetEventMethod = getGetEventMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.GetEventRequest, timeline.v1.TimelineOuterClass.GetEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.GetEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.GetEventResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("GetEvent"))
              .build();
        }
      }
    }
    return getGetEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreateEventRequest,
      timeline.v1.TimelineOuterClass.CreateEventResponse> getCreateEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateEvent",
      requestType = timeline.v1.TimelineOuterClass.CreateEventRequest.class,
      responseType = timeline.v1.TimelineOuterClass.CreateEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreateEventRequest,
      timeline.v1.TimelineOuterClass.CreateEventResponse> getCreateEventMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreateEventRequest, timeline.v1.TimelineOuterClass.CreateEventResponse> getCreateEventMethod;
    if ((getCreateEventMethod = TimelineServiceGrpc.getCreateEventMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getCreateEventMethod = TimelineServiceGrpc.getCreateEventMethod) == null) {
          TimelineServiceGrpc.getCreateEventMethod = getCreateEventMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.CreateEventRequest, timeline.v1.TimelineOuterClass.CreateEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.CreateEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.CreateEventResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("CreateEvent"))
              .build();
        }
      }
    }
    return getCreateEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.UpdateEventRequest,
      timeline.v1.TimelineOuterClass.UpdateEventResponse> getUpdateEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateEvent",
      requestType = timeline.v1.TimelineOuterClass.UpdateEventRequest.class,
      responseType = timeline.v1.TimelineOuterClass.UpdateEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.UpdateEventRequest,
      timeline.v1.TimelineOuterClass.UpdateEventResponse> getUpdateEventMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.UpdateEventRequest, timeline.v1.TimelineOuterClass.UpdateEventResponse> getUpdateEventMethod;
    if ((getUpdateEventMethod = TimelineServiceGrpc.getUpdateEventMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getUpdateEventMethod = TimelineServiceGrpc.getUpdateEventMethod) == null) {
          TimelineServiceGrpc.getUpdateEventMethod = getUpdateEventMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.UpdateEventRequest, timeline.v1.TimelineOuterClass.UpdateEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.UpdateEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.UpdateEventResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("UpdateEvent"))
              .build();
        }
      }
    }
    return getUpdateEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteEventRequest,
      timeline.v1.TimelineOuterClass.DeleteEventResponse> getDeleteEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteEvent",
      requestType = timeline.v1.TimelineOuterClass.DeleteEventRequest.class,
      responseType = timeline.v1.TimelineOuterClass.DeleteEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteEventRequest,
      timeline.v1.TimelineOuterClass.DeleteEventResponse> getDeleteEventMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteEventRequest, timeline.v1.TimelineOuterClass.DeleteEventResponse> getDeleteEventMethod;
    if ((getDeleteEventMethod = TimelineServiceGrpc.getDeleteEventMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getDeleteEventMethod = TimelineServiceGrpc.getDeleteEventMethod) == null) {
          TimelineServiceGrpc.getDeleteEventMethod = getDeleteEventMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.DeleteEventRequest, timeline.v1.TimelineOuterClass.DeleteEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DeleteEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DeleteEventResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("DeleteEvent"))
              .build();
        }
      }
    }
    return getDeleteEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListCategoriesRequest,
      timeline.v1.TimelineOuterClass.ListCategoriesResponse> getListCategoriesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListCategories",
      requestType = timeline.v1.TimelineOuterClass.ListCategoriesRequest.class,
      responseType = timeline.v1.TimelineOuterClass.ListCategoriesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListCategoriesRequest,
      timeline.v1.TimelineOuterClass.ListCategoriesResponse> getListCategoriesMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListCategoriesRequest, timeline.v1.TimelineOuterClass.ListCategoriesResponse> getListCategoriesMethod;
    if ((getListCategoriesMethod = TimelineServiceGrpc.getListCategoriesMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getListCategoriesMethod = TimelineServiceGrpc.getListCategoriesMethod) == null) {
          TimelineServiceGrpc.getListCategoriesMethod = getListCategoriesMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.ListCategoriesRequest, timeline.v1.TimelineOuterClass.ListCategoriesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListCategories"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListCategoriesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListCategoriesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("ListCategories"))
              .build();
        }
      }
    }
    return getListCategoriesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreateCategoryRequest,
      timeline.v1.TimelineOuterClass.CreateCategoryResponse> getCreateCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateCategory",
      requestType = timeline.v1.TimelineOuterClass.CreateCategoryRequest.class,
      responseType = timeline.v1.TimelineOuterClass.CreateCategoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreateCategoryRequest,
      timeline.v1.TimelineOuterClass.CreateCategoryResponse> getCreateCategoryMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreateCategoryRequest, timeline.v1.TimelineOuterClass.CreateCategoryResponse> getCreateCategoryMethod;
    if ((getCreateCategoryMethod = TimelineServiceGrpc.getCreateCategoryMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getCreateCategoryMethod = TimelineServiceGrpc.getCreateCategoryMethod) == null) {
          TimelineServiceGrpc.getCreateCategoryMethod = getCreateCategoryMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.CreateCategoryRequest, timeline.v1.TimelineOuterClass.CreateCategoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.CreateCategoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.CreateCategoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("CreateCategory"))
              .build();
        }
      }
    }
    return getCreateCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteCategoryRequest,
      timeline.v1.TimelineOuterClass.DeleteCategoryResponse> getDeleteCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteCategory",
      requestType = timeline.v1.TimelineOuterClass.DeleteCategoryRequest.class,
      responseType = timeline.v1.TimelineOuterClass.DeleteCategoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteCategoryRequest,
      timeline.v1.TimelineOuterClass.DeleteCategoryResponse> getDeleteCategoryMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteCategoryRequest, timeline.v1.TimelineOuterClass.DeleteCategoryResponse> getDeleteCategoryMethod;
    if ((getDeleteCategoryMethod = TimelineServiceGrpc.getDeleteCategoryMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getDeleteCategoryMethod = TimelineServiceGrpc.getDeleteCategoryMethod) == null) {
          TimelineServiceGrpc.getDeleteCategoryMethod = getDeleteCategoryMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.DeleteCategoryRequest, timeline.v1.TimelineOuterClass.DeleteCategoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DeleteCategoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DeleteCategoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("DeleteCategory"))
              .build();
        }
      }
    }
    return getDeleteCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.UploadFileRequest,
      timeline.v1.TimelineOuterClass.UploadFileResponse> getUploadFileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UploadFile",
      requestType = timeline.v1.TimelineOuterClass.UploadFileRequest.class,
      responseType = timeline.v1.TimelineOuterClass.UploadFileResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.UploadFileRequest,
      timeline.v1.TimelineOuterClass.UploadFileResponse> getUploadFileMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.UploadFileRequest, timeline.v1.TimelineOuterClass.UploadFileResponse> getUploadFileMethod;
    if ((getUploadFileMethod = TimelineServiceGrpc.getUploadFileMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getUploadFileMethod = TimelineServiceGrpc.getUploadFileMethod) == null) {
          TimelineServiceGrpc.getUploadFileMethod = getUploadFileMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.UploadFileRequest, timeline.v1.TimelineOuterClass.UploadFileResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UploadFile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.UploadFileRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.UploadFileResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("UploadFile"))
              .build();
        }
      }
    }
    return getUploadFileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListEventFilesRequest,
      timeline.v1.TimelineOuterClass.ListEventFilesResponse> getListEventFilesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListEventFiles",
      requestType = timeline.v1.TimelineOuterClass.ListEventFilesRequest.class,
      responseType = timeline.v1.TimelineOuterClass.ListEventFilesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListEventFilesRequest,
      timeline.v1.TimelineOuterClass.ListEventFilesResponse> getListEventFilesMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListEventFilesRequest, timeline.v1.TimelineOuterClass.ListEventFilesResponse> getListEventFilesMethod;
    if ((getListEventFilesMethod = TimelineServiceGrpc.getListEventFilesMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getListEventFilesMethod = TimelineServiceGrpc.getListEventFilesMethod) == null) {
          TimelineServiceGrpc.getListEventFilesMethod = getListEventFilesMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.ListEventFilesRequest, timeline.v1.TimelineOuterClass.ListEventFilesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListEventFiles"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListEventFilesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListEventFilesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("ListEventFiles"))
              .build();
        }
      }
    }
    return getListEventFilesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.SetVideoPosterRequest,
      timeline.v1.TimelineOuterClass.SetVideoPosterResponse> getSetVideoPosterMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetVideoPoster",
      requestType = timeline.v1.TimelineOuterClass.SetVideoPosterRequest.class,
      responseType = timeline.v1.TimelineOuterClass.SetVideoPosterResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.SetVideoPosterRequest,
      timeline.v1.TimelineOuterClass.SetVideoPosterResponse> getSetVideoPosterMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.SetVideoPosterRequest, timeline.v1.TimelineOuterClass.SetVideoPosterResponse> getSetVideoPosterMethod;
    if ((getSetVideoPosterMethod = TimelineServiceGrpc.getSetVideoPosterMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getSetVideoPosterMethod = TimelineServiceGrpc.getSetVideoPosterMethod) == null) {
          TimelineServiceGrpc.getSetVideoPosterMethod = getSetVideoPosterMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.SetVideoPosterRequest, timeline.v1.TimelineOuterClass.SetVideoPosterResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetVideoPoster"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.SetVideoPosterRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.SetVideoPosterResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("SetVideoPoster"))
              .build();
        }
      }
    }
    return getSetVideoPosterMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DownloadFileRequest,
      timeline.v1.TimelineOuterClass.FileChunk> getDownloadFileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DownloadFile",
      requestType = timeline.v1.TimelineOuterClass.DownloadFileRequest.class,
      responseType = timeline.v1.TimelineOuterClass.FileChunk.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DownloadFileRequest,
      timeline.v1.TimelineOuterClass.FileChunk> getDownloadFileMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DownloadFileRequest, timeline.v1.TimelineOuterClass.FileChunk> getDownloadFileMethod;
    if ((getDownloadFileMethod = TimelineServiceGrpc.getDownloadFileMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getDownloadFileMethod = TimelineServiceGrpc.getDownloadFileMethod) == null) {
          TimelineServiceGrpc.getDownloadFileMethod = getDownloadFileMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.DownloadFileRequest, timeline.v1.TimelineOuterClass.FileChunk>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DownloadFile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DownloadFileRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.FileChunk.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("DownloadFile"))
              .build();
        }
      }
    }
    return getDownloadFileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetPlaylistRequest,
      timeline.v1.TimelineOuterClass.GetPlaylistResponse> getGetPlaylistMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPlaylist",
      requestType = timeline.v1.TimelineOuterClass.GetPlaylistRequest.class,
      responseType = timeline.v1.TimelineOuterClass.GetPlaylistResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetPlaylistRequest,
      timeline.v1.TimelineOuterClass.GetPlaylistResponse> getGetPlaylistMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetPlaylistRequest, timeline.v1.TimelineOuterClass.GetPlaylistResponse> getGetPlaylistMethod;
    if ((getGetPlaylistMethod = TimelineServiceGrpc.getGetPlaylistMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getGetPlaylistMethod = TimelineServiceGrpc.getGetPlaylistMethod) == null) {
          TimelineServiceGrpc.getGetPlaylistMethod = getGetPlaylistMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.GetPlaylistRequest, timeline.v1.TimelineOuterClass.GetPlaylistResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPlaylist"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.GetPlaylistRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.GetPlaylistResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("GetPlaylist"))
              .build();
        }
      }
    }
    return getGetPlaylistMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DownloadSegmentRequest,
      timeline.v1.TimelineOuterClass.FileChunk> getDownloadSegmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DownloadSegment",
      requestType = timeline.v1.TimelineOuterClass.DownloadSegmentRequest.class,
      responseType = timeline.v1.TimelineOuterClass.FileChunk.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DownloadSegmentRequest,
      timeline.v1.TimelineOuterClass.FileChunk> getDownloadSegmentMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DownloadSegmentRequest, timeline.v1.TimelineOuterClass.FileChunk> getDownloadSegmentMethod;
    if ((getDownloadSegmentMethod = TimelineServiceGrpc.getDownloadSegmentMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getDownloadSegmentMethod = TimelineServiceGrpc.getDownloadSegmentMethod) == null) {
          TimelineServiceGrpc.getDownloadSegmentMethod = getDownloadSegmentMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.DownloadSegmentRequest, timeline.v1.TimelineOuterClass.FileChunk>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DownloadSegment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DownloadSegmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.FileChunk.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("DownloadSegment"))
              .build();
        }
      }
    }
    return getDownloadSegmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteEventFileRequest,
      timeline.v1.TimelineOuterClass.DeleteEventFileResponse> getDeleteEventFileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteEventFile",
      requestType = timeline.v1.TimelineOuterClass.DeleteEventFileRequest.class,
      responseType = timeline.v1.TimelineOuterClass.DeleteEventFileResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteEventFileRequest,
      timeline.v1.TimelineOuterClass.DeleteEventFileResponse> getDeleteEventFileMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteEventFileRequest, timeline.v1.TimelineOuterClass.DeleteEventFileResponse> getDeleteEventFileMethod;
    if ((getDeleteEventFileMethod = TimelineServiceGrpc.getDeleteEventFileMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getDeleteEventFileMethod = TimelineServiceGrpc.getDeleteEventFileMethod) == null) {
          TimelineServiceGrpc.getDeleteEventFileMethod = getDeleteEventFileMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.DeleteEventFileRequest, timeline.v1.TimelineOuterClass.DeleteEventFileResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteEventFile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DeleteEventFileRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DeleteEventFileResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("DeleteEventFile"))
              .build();
        }
      }
    }
    return getDeleteEventFileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetUploadSettingsRequest,
      timeline.v1.TimelineOuterClass.GetUploadSettingsResponse> getGetUploadSettingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetUploadSettings",
      requestType = timeline.v1.TimelineOuterClass.GetUploadSettingsRequest.class,
      responseType = timeline.v1.TimelineOuterClass.GetUploadSettingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetUploadSettingsRequest,
      timeline.v1.TimelineOuterClass.GetUploadSettingsResponse> getGetUploadSettingsMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetUploadSettingsRequest, timeline.v1.TimelineOuterClass.GetUploadSettingsResponse> getGetUploadSettingsMethod;
    if ((getGetUploadSettingsMethod = TimelineServiceGrpc.getGetUploadSettingsMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getGetUploadSettingsMethod = TimelineServiceGrpc.getGetUploadSettingsMethod) == null) {
          TimelineServiceGrpc.getGetUploadSettingsMethod = getGetUploadSettingsMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.GetUploadSettingsRequest, timeline.v1.TimelineOuterClass.GetUploadSettingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetUploadSettings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.GetUploadSettingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.GetUploadSettingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("GetUploadSettings"))
              .build();
        }
      }
    }
    return getGetUploadSettingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreateVideoUploadRequest,
      timeline.v1.TimelineOuterClass.CreateVideoUploadResponse> getCreateVideoUploadMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateVideoUpload",
      requestType = timeline.v1.TimelineOuterClass.CreateVideoUploadRequest.class,
      responseType = timeline.v1.TimelineOuterClass.CreateVideoUploadResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreateVideoUploadRequest,
      timeline.v1.TimelineOuterClass.CreateVideoUploadResponse> getCreateVideoUploadMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreateVideoUploadRequest, timeline.v1.TimelineOuterClass.CreateVideoUploadResponse> getCreateVideoUploadMethod;
    if ((getCreateVideoUploadMethod = TimelineServiceGrpc.getCreateVideoUploadMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getCreateVideoUploadMethod = TimelineServiceGrpc.getCreateVideoUploadMethod) == null) {
          TimelineServiceGrpc.getCreateVideoUploadMethod = getCreateVideoUploadMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.CreateVideoUploadRequest, timeline.v1.TimelineOuterClass.CreateVideoUploadResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateVideoUpload"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.CreateVideoUploadRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.CreateVideoUploadResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("CreateVideoUpload"))
              .build();
        }
      }
    }
    return getCreateVideoUploadMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.RequestVideoPreviewRequest,
      timeline.v1.TimelineOuterClass.RequestVideoPreviewResponse> getRequestVideoPreviewMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RequestVideoPreview",
      requestType = timeline.v1.TimelineOuterClass.RequestVideoPreviewRequest.class,
      responseType = timeline.v1.TimelineOuterClass.RequestVideoPreviewResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.RequestVideoPreviewRequest,
      timeline.v1.TimelineOuterClass.RequestVideoPreviewResponse> getRequestVideoPreviewMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.RequestVideoPreviewRequest, timeline.v1.TimelineOuterClass.RequestVideoPreviewResponse> getRequestVideoPreviewMethod;
    if ((getRequestVideoPreviewMethod = TimelineServiceGrpc.getRequestVideoPreviewMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getRequestVideoPreviewMethod = TimelineServiceGrpc.getRequestVideoPreviewMethod) == null) {
          TimelineServiceGrpc.getRequestVideoPreviewMethod = getRequestVideoPreviewMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.RequestVideoPreviewRequest, timeline.v1.TimelineOuterClass.RequestVideoPreviewResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RequestVideoPreview"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.RequestVideoPreviewRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.RequestVideoPreviewResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("RequestVideoPreview"))
              .build();
        }
      }
    }
    return getRequestVideoPreviewMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CompleteVideoUploadRequest,
      timeline.v1.TimelineOuterClass.CompleteVideoUploadResponse> getCompleteVideoUploadMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CompleteVideoUpload",
      requestType = timeline.v1.TimelineOuterClass.CompleteVideoUploadRequest.class,
      responseType = timeline.v1.TimelineOuterClass.CompleteVideoUploadResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CompleteVideoUploadRequest,
      timeline.v1.TimelineOuterClass.CompleteVideoUploadResponse> getCompleteVideoUploadMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CompleteVideoUploadRequest, timeline.v1.TimelineOuterClass.CompleteVideoUploadResponse> getCompleteVideoUploadMethod;
    if ((getCompleteVideoUploadMethod = TimelineServiceGrpc.getCompleteVideoUploadMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getCompleteVideoUploadMethod = TimelineServiceGrpc.getCompleteVideoUploadMethod) == null) {
          TimelineServiceGrpc.getCompleteVideoUploadMethod = getCompleteVideoUploadMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.CompleteVideoUploadRequest, timeline.v1.TimelineOuterClass.CompleteVideoUploadResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CompleteVideoUpload"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.CompleteVideoUploadRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.CompleteVideoUploadResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("CompleteVideoUpload"))
              .build();
        }
      }
    }
    return getCompleteVideoUploadMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteVideoUploadRequest,
      timeline.v1.TimelineOuterClass.DeleteVideoUploadResponse> getDeleteVideoUploadMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteVideoUpload",
      requestType = timeline.v1.TimelineOuterClass.DeleteVideoUploadRequest.class,
      responseType = timeline.v1.TimelineOuterClass.DeleteVideoUploadResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteVideoUploadRequest,
      timeline.v1.TimelineOuterClass.DeleteVideoUploadResponse> getDeleteVideoUploadMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DeleteVideoUploadRequest, timeline.v1.TimelineOuterClass.DeleteVideoUploadResponse> getDeleteVideoUploadMethod;
    if ((getDeleteVideoUploadMethod = TimelineServiceGrpc.getDeleteVideoUploadMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getDeleteVideoUploadMethod = TimelineServiceGrpc.getDeleteVideoUploadMethod) == null) {
          TimelineServiceGrpc.getDeleteVideoUploadMethod = getDeleteVideoUploadMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.DeleteVideoUploadRequest, timeline.v1.TimelineOuterClass.DeleteVideoUploadResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteVideoUpload"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DeleteVideoUploadRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DeleteVideoUploadResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("DeleteVideoUpload"))
              .build();
        }
      }
    }
    return getDeleteVideoUploadMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListSharingRequest,
      timeline.v1.TimelineOuterClass.ListSharingResponse> getListSharingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListSharing",
      requestType = timeline.v1.TimelineOuterClass.ListSharingRequest.class,
      responseType = timeline.v1.TimelineOuterClass.ListSharingResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListSharingRequest,
      timeline.v1.TimelineOuterClass.ListSharingResponse> getListSharingMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListSharingRequest, timeline.v1.TimelineOuterClass.ListSharingResponse> getListSharingMethod;
    if ((getListSharingMethod = TimelineServiceGrpc.getListSharingMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getListSharingMethod = TimelineServiceGrpc.getListSharingMethod) == null) {
          TimelineServiceGrpc.getListSharingMethod = getListSharingMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.ListSharingRequest, timeline.v1.TimelineOuterClass.ListSharingResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListSharing"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListSharingRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListSharingResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("ListSharing"))
              .build();
        }
      }
    }
    return getListSharingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.AddGrantRequest,
      timeline.v1.TimelineOuterClass.AddGrantResponse> getAddGrantMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddGrant",
      requestType = timeline.v1.TimelineOuterClass.AddGrantRequest.class,
      responseType = timeline.v1.TimelineOuterClass.AddGrantResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.AddGrantRequest,
      timeline.v1.TimelineOuterClass.AddGrantResponse> getAddGrantMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.AddGrantRequest, timeline.v1.TimelineOuterClass.AddGrantResponse> getAddGrantMethod;
    if ((getAddGrantMethod = TimelineServiceGrpc.getAddGrantMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getAddGrantMethod = TimelineServiceGrpc.getAddGrantMethod) == null) {
          TimelineServiceGrpc.getAddGrantMethod = getAddGrantMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.AddGrantRequest, timeline.v1.TimelineOuterClass.AddGrantResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddGrant"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.AddGrantRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.AddGrantResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("AddGrant"))
              .build();
        }
      }
    }
    return getAddGrantMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.UpdateGrantRoleRequest,
      timeline.v1.TimelineOuterClass.UpdateGrantRoleResponse> getUpdateGrantRoleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateGrantRole",
      requestType = timeline.v1.TimelineOuterClass.UpdateGrantRoleRequest.class,
      responseType = timeline.v1.TimelineOuterClass.UpdateGrantRoleResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.UpdateGrantRoleRequest,
      timeline.v1.TimelineOuterClass.UpdateGrantRoleResponse> getUpdateGrantRoleMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.UpdateGrantRoleRequest, timeline.v1.TimelineOuterClass.UpdateGrantRoleResponse> getUpdateGrantRoleMethod;
    if ((getUpdateGrantRoleMethod = TimelineServiceGrpc.getUpdateGrantRoleMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getUpdateGrantRoleMethod = TimelineServiceGrpc.getUpdateGrantRoleMethod) == null) {
          TimelineServiceGrpc.getUpdateGrantRoleMethod = getUpdateGrantRoleMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.UpdateGrantRoleRequest, timeline.v1.TimelineOuterClass.UpdateGrantRoleResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateGrantRole"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.UpdateGrantRoleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.UpdateGrantRoleResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("UpdateGrantRole"))
              .build();
        }
      }
    }
    return getUpdateGrantRoleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.RevokeGrantRequest,
      timeline.v1.TimelineOuterClass.RevokeGrantResponse> getRevokeGrantMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RevokeGrant",
      requestType = timeline.v1.TimelineOuterClass.RevokeGrantRequest.class,
      responseType = timeline.v1.TimelineOuterClass.RevokeGrantResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.RevokeGrantRequest,
      timeline.v1.TimelineOuterClass.RevokeGrantResponse> getRevokeGrantMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.RevokeGrantRequest, timeline.v1.TimelineOuterClass.RevokeGrantResponse> getRevokeGrantMethod;
    if ((getRevokeGrantMethod = TimelineServiceGrpc.getRevokeGrantMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getRevokeGrantMethod = TimelineServiceGrpc.getRevokeGrantMethod) == null) {
          TimelineServiceGrpc.getRevokeGrantMethod = getRevokeGrantMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.RevokeGrantRequest, timeline.v1.TimelineOuterClass.RevokeGrantResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RevokeGrant"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.RevokeGrantRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.RevokeGrantResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("RevokeGrant"))
              .build();
        }
      }
    }
    return getRevokeGrantMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.SetEventModeRequest,
      timeline.v1.TimelineOuterClass.SetEventModeResponse> getSetEventModeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetEventMode",
      requestType = timeline.v1.TimelineOuterClass.SetEventModeRequest.class,
      responseType = timeline.v1.TimelineOuterClass.SetEventModeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.SetEventModeRequest,
      timeline.v1.TimelineOuterClass.SetEventModeResponse> getSetEventModeMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.SetEventModeRequest, timeline.v1.TimelineOuterClass.SetEventModeResponse> getSetEventModeMethod;
    if ((getSetEventModeMethod = TimelineServiceGrpc.getSetEventModeMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getSetEventModeMethod = TimelineServiceGrpc.getSetEventModeMethod) == null) {
          TimelineServiceGrpc.getSetEventModeMethod = getSetEventModeMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.SetEventModeRequest, timeline.v1.TimelineOuterClass.SetEventModeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetEventMode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.SetEventModeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.SetEventModeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("SetEventMode"))
              .build();
        }
      }
    }
    return getSetEventModeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreatePublicLinkRequest,
      timeline.v1.TimelineOuterClass.CreatePublicLinkResponse> getCreatePublicLinkMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreatePublicLink",
      requestType = timeline.v1.TimelineOuterClass.CreatePublicLinkRequest.class,
      responseType = timeline.v1.TimelineOuterClass.CreatePublicLinkResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreatePublicLinkRequest,
      timeline.v1.TimelineOuterClass.CreatePublicLinkResponse> getCreatePublicLinkMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.CreatePublicLinkRequest, timeline.v1.TimelineOuterClass.CreatePublicLinkResponse> getCreatePublicLinkMethod;
    if ((getCreatePublicLinkMethod = TimelineServiceGrpc.getCreatePublicLinkMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getCreatePublicLinkMethod = TimelineServiceGrpc.getCreatePublicLinkMethod) == null) {
          TimelineServiceGrpc.getCreatePublicLinkMethod = getCreatePublicLinkMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.CreatePublicLinkRequest, timeline.v1.TimelineOuterClass.CreatePublicLinkResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreatePublicLink"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.CreatePublicLinkRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.CreatePublicLinkResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("CreatePublicLink"))
              .build();
        }
      }
    }
    return getCreatePublicLinkMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.RevokePublicLinkRequest,
      timeline.v1.TimelineOuterClass.RevokePublicLinkResponse> getRevokePublicLinkMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RevokePublicLink",
      requestType = timeline.v1.TimelineOuterClass.RevokePublicLinkRequest.class,
      responseType = timeline.v1.TimelineOuterClass.RevokePublicLinkResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.RevokePublicLinkRequest,
      timeline.v1.TimelineOuterClass.RevokePublicLinkResponse> getRevokePublicLinkMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.RevokePublicLinkRequest, timeline.v1.TimelineOuterClass.RevokePublicLinkResponse> getRevokePublicLinkMethod;
    if ((getRevokePublicLinkMethod = TimelineServiceGrpc.getRevokePublicLinkMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getRevokePublicLinkMethod = TimelineServiceGrpc.getRevokePublicLinkMethod) == null) {
          TimelineServiceGrpc.getRevokePublicLinkMethod = getRevokePublicLinkMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.RevokePublicLinkRequest, timeline.v1.TimelineOuterClass.RevokePublicLinkResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RevokePublicLink"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.RevokePublicLinkRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.RevokePublicLinkResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("RevokePublicLink"))
              .build();
        }
      }
    }
    return getRevokePublicLinkMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListSharedWithMeRequest,
      timeline.v1.TimelineOuterClass.ListSharedWithMeResponse> getListSharedWithMeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListSharedWithMe",
      requestType = timeline.v1.TimelineOuterClass.ListSharedWithMeRequest.class,
      responseType = timeline.v1.TimelineOuterClass.ListSharedWithMeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListSharedWithMeRequest,
      timeline.v1.TimelineOuterClass.ListSharedWithMeResponse> getListSharedWithMeMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.ListSharedWithMeRequest, timeline.v1.TimelineOuterClass.ListSharedWithMeResponse> getListSharedWithMeMethod;
    if ((getListSharedWithMeMethod = TimelineServiceGrpc.getListSharedWithMeMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getListSharedWithMeMethod = TimelineServiceGrpc.getListSharedWithMeMethod) == null) {
          TimelineServiceGrpc.getListSharedWithMeMethod = getListSharedWithMeMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.ListSharedWithMeRequest, timeline.v1.TimelineOuterClass.ListSharedWithMeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListSharedWithMe"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListSharedWithMeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.ListSharedWithMeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("ListSharedWithMe"))
              .build();
        }
      }
    }
    return getListSharedWithMeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetPublicResourceRequest,
      timeline.v1.TimelineOuterClass.GetPublicResourceResponse> getGetPublicResourceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPublicResource",
      requestType = timeline.v1.TimelineOuterClass.GetPublicResourceRequest.class,
      responseType = timeline.v1.TimelineOuterClass.GetPublicResourceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetPublicResourceRequest,
      timeline.v1.TimelineOuterClass.GetPublicResourceResponse> getGetPublicResourceMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetPublicResourceRequest, timeline.v1.TimelineOuterClass.GetPublicResourceResponse> getGetPublicResourceMethod;
    if ((getGetPublicResourceMethod = TimelineServiceGrpc.getGetPublicResourceMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getGetPublicResourceMethod = TimelineServiceGrpc.getGetPublicResourceMethod) == null) {
          TimelineServiceGrpc.getGetPublicResourceMethod = getGetPublicResourceMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.GetPublicResourceRequest, timeline.v1.TimelineOuterClass.GetPublicResourceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPublicResource"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.GetPublicResourceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.GetPublicResourceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("GetPublicResource"))
              .build();
        }
      }
    }
    return getGetPublicResourceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DownloadPublicFileRequest,
      timeline.v1.TimelineOuterClass.FileChunk> getDownloadPublicFileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DownloadPublicFile",
      requestType = timeline.v1.TimelineOuterClass.DownloadPublicFileRequest.class,
      responseType = timeline.v1.TimelineOuterClass.FileChunk.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DownloadPublicFileRequest,
      timeline.v1.TimelineOuterClass.FileChunk> getDownloadPublicFileMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DownloadPublicFileRequest, timeline.v1.TimelineOuterClass.FileChunk> getDownloadPublicFileMethod;
    if ((getDownloadPublicFileMethod = TimelineServiceGrpc.getDownloadPublicFileMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getDownloadPublicFileMethod = TimelineServiceGrpc.getDownloadPublicFileMethod) == null) {
          TimelineServiceGrpc.getDownloadPublicFileMethod = getDownloadPublicFileMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.DownloadPublicFileRequest, timeline.v1.TimelineOuterClass.FileChunk>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DownloadPublicFile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DownloadPublicFileRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.FileChunk.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("DownloadPublicFile"))
              .build();
        }
      }
    }
    return getDownloadPublicFileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetPublicPlaylistRequest,
      timeline.v1.TimelineOuterClass.GetPublicPlaylistResponse> getGetPublicPlaylistMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPublicPlaylist",
      requestType = timeline.v1.TimelineOuterClass.GetPublicPlaylistRequest.class,
      responseType = timeline.v1.TimelineOuterClass.GetPublicPlaylistResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetPublicPlaylistRequest,
      timeline.v1.TimelineOuterClass.GetPublicPlaylistResponse> getGetPublicPlaylistMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.GetPublicPlaylistRequest, timeline.v1.TimelineOuterClass.GetPublicPlaylistResponse> getGetPublicPlaylistMethod;
    if ((getGetPublicPlaylistMethod = TimelineServiceGrpc.getGetPublicPlaylistMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getGetPublicPlaylistMethod = TimelineServiceGrpc.getGetPublicPlaylistMethod) == null) {
          TimelineServiceGrpc.getGetPublicPlaylistMethod = getGetPublicPlaylistMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.GetPublicPlaylistRequest, timeline.v1.TimelineOuterClass.GetPublicPlaylistResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPublicPlaylist"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.GetPublicPlaylistRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.GetPublicPlaylistResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("GetPublicPlaylist"))
              .build();
        }
      }
    }
    return getGetPublicPlaylistMethod;
  }

  private static volatile io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DownloadPublicSegmentRequest,
      timeline.v1.TimelineOuterClass.FileChunk> getDownloadPublicSegmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DownloadPublicSegment",
      requestType = timeline.v1.TimelineOuterClass.DownloadPublicSegmentRequest.class,
      responseType = timeline.v1.TimelineOuterClass.FileChunk.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DownloadPublicSegmentRequest,
      timeline.v1.TimelineOuterClass.FileChunk> getDownloadPublicSegmentMethod() {
    io.grpc.MethodDescriptor<timeline.v1.TimelineOuterClass.DownloadPublicSegmentRequest, timeline.v1.TimelineOuterClass.FileChunk> getDownloadPublicSegmentMethod;
    if ((getDownloadPublicSegmentMethod = TimelineServiceGrpc.getDownloadPublicSegmentMethod) == null) {
      synchronized (TimelineServiceGrpc.class) {
        if ((getDownloadPublicSegmentMethod = TimelineServiceGrpc.getDownloadPublicSegmentMethod) == null) {
          TimelineServiceGrpc.getDownloadPublicSegmentMethod = getDownloadPublicSegmentMethod =
              io.grpc.MethodDescriptor.<timeline.v1.TimelineOuterClass.DownloadPublicSegmentRequest, timeline.v1.TimelineOuterClass.FileChunk>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DownloadPublicSegment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.DownloadPublicSegmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  timeline.v1.TimelineOuterClass.FileChunk.getDefaultInstance()))
              .setSchemaDescriptor(new TimelineServiceMethodDescriptorSupplier("DownloadPublicSegment"))
              .build();
        }
      }
    }
    return getDownloadPublicSegmentMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TimelineServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TimelineServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TimelineServiceStub>() {
        @java.lang.Override
        public TimelineServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TimelineServiceStub(channel, callOptions);
        }
      };
    return TimelineServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TimelineServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TimelineServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TimelineServiceBlockingStub>() {
        @java.lang.Override
        public TimelineServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TimelineServiceBlockingStub(channel, callOptions);
        }
      };
    return TimelineServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TimelineServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TimelineServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TimelineServiceFutureStub>() {
        @java.lang.Override
        public TimelineServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TimelineServiceFutureStub(channel, callOptions);
        }
      };
    return TimelineServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * TimelineService keeps the milestones of a life: a person owns timelines, a timeline holds events with notes,
   * photos and documents. A whole timeline, or one event of it, can be shared with a family workspace, with a person
   * (invited by e-mail) or with a public link. Nothing here names a workspace: a timeline belongs to its owner.
   * Who may do what: the owner of a timeline does everything; an editor adds events, changes the events they see and
   * deletes the ones they made; a viewer reads. A caller who may not see a thing gets NOT_FOUND, as if it did not
   * exist. Public links are anonymous: GetPublicResource and DownloadPublicFile take the service token of the gateway.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * ListTimelines lists the own timelines (a default one is made for a user who has none) and those shared with
     * the caller. Permission: timeline:entry:read.
     * </pre>
     */
    default void listTimelines(timeline.v1.TimelineOuterClass.ListTimelinesRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListTimelinesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListTimelinesMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetTimeline returns one timeline the caller may view. Permission: timeline:entry:read.
     * </pre>
     */
    default void getTimeline(timeline.v1.TimelineOuterClass.GetTimelineRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetTimelineResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTimelineMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateTimeline adds a timeline; idempotent on the id the client made. Permission: timeline:entry:write.
     * </pre>
     */
    default void createTimeline(timeline.v1.TimelineOuterClass.CreateTimelineRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreateTimelineResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTimelineMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateTimeline renames a timeline (owner). Permission: timeline:entry:write.
     * </pre>
     */
    default void updateTimeline(timeline.v1.TimelineOuterClass.UpdateTimelineRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UpdateTimelineResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTimelineMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteTimeline deletes a timeline with its events and files (owner). Permission: timeline:entry:write.
     * </pre>
     */
    default void deleteTimeline(timeline.v1.TimelineOuterClass.DeleteTimelineRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteTimelineResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteTimelineMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListEvents lists the events of a timeline, newest first, for a caller who may view the timeline (a person who
     * was only given single events uses ListSharedWithMe and GetEvent). Permission: timeline:entry:read.
     * </pre>
     */
    default void listEvents(timeline.v1.TimelineOuterClass.ListEventsRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListEventsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListTimelineYears counts the events of a timeline by year and month, the newest first, for a caller who may view
     * the timeline. Only events the caller may view are counted. Permission: timeline:entry:read.
     * </pre>
     */
    default void listTimelineYears(timeline.v1.TimelineOuterClass.ListTimelineYearsRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListTimelineYearsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListTimelineYearsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetEvent returns one event the caller may view. Permission: timeline:entry:read.
     * </pre>
     */
    default void getEvent(timeline.v1.TimelineOuterClass.GetEventRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetEventMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateEvent adds an event; idempotent on the id. Permission: timeline:entry:write.
     * </pre>
     */
    default void createEvent(timeline.v1.TimelineOuterClass.CreateEventRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreateEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateEventMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateEvent changes an event; a stale expected_version is ABORTED. Permission: timeline:entry:write.
     * </pre>
     */
    default void updateEvent(timeline.v1.TimelineOuterClass.UpdateEventRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UpdateEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateEventMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteEvent deletes an event and its files. Permission: timeline:entry:write.
     * </pre>
     */
    default void deleteEvent(timeline.v1.TimelineOuterClass.DeleteEventRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteEventMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListCategories lists the system categories and those of the caller. Permission: timeline:entry:read.
     * </pre>
     */
    default void listCategories(timeline.v1.TimelineOuterClass.ListCategoriesRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListCategoriesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListCategoriesMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateCategory adds a category of the caller. Permission: timeline:entry:write.
     * </pre>
     */
    default void createCategory(timeline.v1.TimelineOuterClass.CreateCategoryRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreateCategoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateCategoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteCategory removes a category of the caller; its events move to "other". Permission: timeline:entry:write.
     * </pre>
     */
    default void deleteCategory(timeline.v1.TimelineOuterClass.DeleteCategoryRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteCategoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteCategoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * UploadFile adds a file to an event: the first message names the event and the file, every message has the next
     * part of the bytes. The server checks the content and removes the metadata of pictures. Permission: timeline:entry:write.
     * </pre>
     */
    default io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UploadFileRequest> uploadFile(
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UploadFileResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getUploadFileMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListEventFiles lists the files of an event. Permission: timeline:entry:read.
     * </pre>
     */
    default void listEventFiles(timeline.v1.TimelineOuterClass.ListEventFilesRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListEventFilesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListEventFilesMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetVideoPoster replaces the picture a video is shown with: the first message has the ids, every message the next part
     * of a JPEG, PNG or WebP. Permission: timeline:entry:write.
     * </pre>
     */
    default io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.SetVideoPosterRequest> setVideoPoster(
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.SetVideoPosterResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getSetVideoPosterMethod(), responseObserver);
    }

    /**
     * <pre>
     * DownloadFile streams a file (or its thumbnail) of an event the caller may view. Permission: timeline:entry:read.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    default void downloadFile(timeline.v1.TimelineOuterClass.DownloadFileRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.FileChunk> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDownloadFileMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetPlaylist tells the segments of a streamable file, for a player that fetches them one at a time.
     * Permission: timeline:entry:read, and as DownloadFile.
     * </pre>
     */
    default void getPlaylist(timeline.v1.TimelineOuterClass.GetPlaylistRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetPlaylistResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPlaylistMethod(), responseObserver);
    }

    /**
     * <pre>
     * DownloadSegment streams one segment of a streamable file. Permission: timeline:entry:read, and as DownloadFile.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    default void downloadSegment(timeline.v1.TimelineOuterClass.DownloadSegmentRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.FileChunk> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDownloadSegmentMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteEventFile removes a file of an event. Permission: timeline:entry:write.
     * </pre>
     */
    default void deleteEventFile(timeline.v1.TimelineOuterClass.DeleteEventFileRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteEventFileResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteEventFileMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetUploadSettings tells the limits of video and audio uploads. Permission: timeline:entry:read.
     * </pre>
     */
    default void getUploadSettings(timeline.v1.TimelineOuterClass.GetUploadSettingsRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetUploadSettingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetUploadSettingsMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateVideoUpload reserves a video (or, with kind "audio", an audio) file of an event and answers where the browser
     * uploads the original; idempotent on the id. The other calls of video uploads serve audio too. Permission: timeline:entry:write.
     * </pre>
     */
    default void createVideoUpload(timeline.v1.TimelineOuterClass.CreateVideoUploadRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreateVideoUploadResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateVideoUploadMethod(), responseObserver);
    }

    /**
     * <pre>
     * RequestVideoPreview asks for a copy the browser can play, to choose the part to keep. Permission: timeline:entry:write.
     * </pre>
     */
    default void requestVideoPreview(timeline.v1.TimelineOuterClass.RequestVideoPreviewRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.RequestVideoPreviewResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRequestVideoPreviewMethod(), responseObserver);
    }

    /**
     * <pre>
     * CompleteVideoUpload says which part of the uploaded video to keep (audio is kept whole: no start, no duration). The clip becomes a file of the event once it is
     * made. Permission: timeline:entry:write.
     * </pre>
     */
    default void completeVideoUpload(timeline.v1.TimelineOuterClass.CompleteVideoUploadRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CompleteVideoUploadResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCompleteVideoUploadMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteVideoUpload gives up a video that is not a file yet; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    default void deleteVideoUpload(timeline.v1.TimelineOuterClass.DeleteVideoUploadRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteVideoUploadResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteVideoUploadMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListSharing returns who a timeline or an event is shared with. Permission: timeline:entry:read.
     * </pre>
     */
    default void listSharing(timeline.v1.TimelineOuterClass.ListSharingRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListSharingResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListSharingMethod(), responseObserver);
    }

    /**
     * <pre>
     * AddGrant shares a timeline or an event with a family or a person; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    default void addGrant(timeline.v1.TimelineOuterClass.AddGrantRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.AddGrantResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddGrantMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateGrantRole changes the role of a grant of a timeline. Permission: timeline:entry:write.
     * </pre>
     */
    default void updateGrantRole(timeline.v1.TimelineOuterClass.UpdateGrantRoleRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UpdateGrantRoleResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateGrantRoleMethod(), responseObserver);
    }

    /**
     * <pre>
     * RevokeGrant takes a grant back; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    default void revokeGrant(timeline.v1.TimelineOuterClass.RevokeGrantRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.RevokeGrantResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRevokeGrantMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetEventMode sets inherit, private or extra; leaving extra revokes the grants and links of the event.
     * Permission: timeline:entry:write.
     * </pre>
     */
    default void setEventMode(timeline.v1.TimelineOuterClass.SetEventModeRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.SetEventModeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetEventModeMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreatePublicLink makes a link (owner; an event must be in mode extra). The token is returned once.
     * Permission: timeline:entry:write.
     * </pre>
     */
    default void createPublicLink(timeline.v1.TimelineOuterClass.CreatePublicLinkRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreatePublicLinkResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreatePublicLinkMethod(), responseObserver);
    }

    /**
     * <pre>
     * RevokePublicLink stops a link; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    default void revokePublicLink(timeline.v1.TimelineOuterClass.RevokePublicLinkRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.RevokePublicLinkResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRevokePublicLinkMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListSharedWithMe lists the timelines and the single events shared with the caller. Permission: timeline:entry:read.
     * </pre>
     */
    default void listSharedWithMe(timeline.v1.TimelineOuterClass.ListSharedWithMeRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListSharedWithMeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListSharedWithMeMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetPublicResource reads what a public link shows. It is called by the gateway for the anonymous request, so it
     * takes a service token and refuses user tokens. NOT_FOUND when the link is unknown, revoked or expired.
     * </pre>
     */
    default void getPublicResource(timeline.v1.TimelineOuterClass.GetPublicResourceRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetPublicResourceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPublicResourceMethod(), responseObserver);
    }

    /**
     * <pre>
     * DownloadPublicFile streams a file through a public link with include_files; same caller as GetPublicResource.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    default void downloadPublicFile(timeline.v1.TimelineOuterClass.DownloadPublicFileRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.FileChunk> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDownloadPublicFileMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetPublicPlaylist is GetPlaylist through a public link with include_files.
     * </pre>
     */
    default void getPublicPlaylist(timeline.v1.TimelineOuterClass.GetPublicPlaylistRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetPublicPlaylistResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPublicPlaylistMethod(), responseObserver);
    }

    /**
     * <pre>
     * DownloadPublicSegment is DownloadSegment through a public link with include_files.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    default void downloadPublicSegment(timeline.v1.TimelineOuterClass.DownloadPublicSegmentRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.FileChunk> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDownloadPublicSegmentMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service TimelineService.
   * <pre>
   * TimelineService keeps the milestones of a life: a person owns timelines, a timeline holds events with notes,
   * photos and documents. A whole timeline, or one event of it, can be shared with a family workspace, with a person
   * (invited by e-mail) or with a public link. Nothing here names a workspace: a timeline belongs to its owner.
   * Who may do what: the owner of a timeline does everything; an editor adds events, changes the events they see and
   * deletes the ones they made; a viewer reads. A caller who may not see a thing gets NOT_FOUND, as if it did not
   * exist. Public links are anonymous: GetPublicResource and DownloadPublicFile take the service token of the gateway.
   * </pre>
   */
  public static abstract class TimelineServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return TimelineServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service TimelineService.
   * <pre>
   * TimelineService keeps the milestones of a life: a person owns timelines, a timeline holds events with notes,
   * photos and documents. A whole timeline, or one event of it, can be shared with a family workspace, with a person
   * (invited by e-mail) or with a public link. Nothing here names a workspace: a timeline belongs to its owner.
   * Who may do what: the owner of a timeline does everything; an editor adds events, changes the events they see and
   * deletes the ones they made; a viewer reads. A caller who may not see a thing gets NOT_FOUND, as if it did not
   * exist. Public links are anonymous: GetPublicResource and DownloadPublicFile take the service token of the gateway.
   * </pre>
   */
  public static final class TimelineServiceStub
      extends io.grpc.stub.AbstractAsyncStub<TimelineServiceStub> {
    private TimelineServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TimelineServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TimelineServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListTimelines lists the own timelines (a default one is made for a user who has none) and those shared with
     * the caller. Permission: timeline:entry:read.
     * </pre>
     */
    public void listTimelines(timeline.v1.TimelineOuterClass.ListTimelinesRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListTimelinesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListTimelinesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetTimeline returns one timeline the caller may view. Permission: timeline:entry:read.
     * </pre>
     */
    public void getTimeline(timeline.v1.TimelineOuterClass.GetTimelineRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetTimelineResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTimelineMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateTimeline adds a timeline; idempotent on the id the client made. Permission: timeline:entry:write.
     * </pre>
     */
    public void createTimeline(timeline.v1.TimelineOuterClass.CreateTimelineRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreateTimelineResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTimelineMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateTimeline renames a timeline (owner). Permission: timeline:entry:write.
     * </pre>
     */
    public void updateTimeline(timeline.v1.TimelineOuterClass.UpdateTimelineRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UpdateTimelineResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTimelineMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteTimeline deletes a timeline with its events and files (owner). Permission: timeline:entry:write.
     * </pre>
     */
    public void deleteTimeline(timeline.v1.TimelineOuterClass.DeleteTimelineRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteTimelineResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteTimelineMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListEvents lists the events of a timeline, newest first, for a caller who may view the timeline (a person who
     * was only given single events uses ListSharedWithMe and GetEvent). Permission: timeline:entry:read.
     * </pre>
     */
    public void listEvents(timeline.v1.TimelineOuterClass.ListEventsRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListEventsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListTimelineYears counts the events of a timeline by year and month, the newest first, for a caller who may view
     * the timeline. Only events the caller may view are counted. Permission: timeline:entry:read.
     * </pre>
     */
    public void listTimelineYears(timeline.v1.TimelineOuterClass.ListTimelineYearsRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListTimelineYearsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListTimelineYearsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetEvent returns one event the caller may view. Permission: timeline:entry:read.
     * </pre>
     */
    public void getEvent(timeline.v1.TimelineOuterClass.GetEventRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateEvent adds an event; idempotent on the id. Permission: timeline:entry:write.
     * </pre>
     */
    public void createEvent(timeline.v1.TimelineOuterClass.CreateEventRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreateEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateEvent changes an event; a stale expected_version is ABORTED. Permission: timeline:entry:write.
     * </pre>
     */
    public void updateEvent(timeline.v1.TimelineOuterClass.UpdateEventRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UpdateEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteEvent deletes an event and its files. Permission: timeline:entry:write.
     * </pre>
     */
    public void deleteEvent(timeline.v1.TimelineOuterClass.DeleteEventRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListCategories lists the system categories and those of the caller. Permission: timeline:entry:read.
     * </pre>
     */
    public void listCategories(timeline.v1.TimelineOuterClass.ListCategoriesRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListCategoriesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListCategoriesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateCategory adds a category of the caller. Permission: timeline:entry:write.
     * </pre>
     */
    public void createCategory(timeline.v1.TimelineOuterClass.CreateCategoryRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreateCategoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateCategoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteCategory removes a category of the caller; its events move to "other". Permission: timeline:entry:write.
     * </pre>
     */
    public void deleteCategory(timeline.v1.TimelineOuterClass.DeleteCategoryRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteCategoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteCategoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UploadFile adds a file to an event: the first message names the event and the file, every message has the next
     * part of the bytes. The server checks the content and removes the metadata of pictures. Permission: timeline:entry:write.
     * </pre>
     */
    public io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UploadFileRequest> uploadFile(
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UploadFileResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getUploadFileMethod(), getCallOptions()), responseObserver);
    }

    /**
     * <pre>
     * ListEventFiles lists the files of an event. Permission: timeline:entry:read.
     * </pre>
     */
    public void listEventFiles(timeline.v1.TimelineOuterClass.ListEventFilesRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListEventFilesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListEventFilesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetVideoPoster replaces the picture a video is shown with: the first message has the ids, every message the next part
     * of a JPEG, PNG or WebP. Permission: timeline:entry:write.
     * </pre>
     */
    public io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.SetVideoPosterRequest> setVideoPoster(
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.SetVideoPosterResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getSetVideoPosterMethod(), getCallOptions()), responseObserver);
    }

    /**
     * <pre>
     * DownloadFile streams a file (or its thumbnail) of an event the caller may view. Permission: timeline:entry:read.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    public void downloadFile(timeline.v1.TimelineOuterClass.DownloadFileRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.FileChunk> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getDownloadFileMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetPlaylist tells the segments of a streamable file, for a player that fetches them one at a time.
     * Permission: timeline:entry:read, and as DownloadFile.
     * </pre>
     */
    public void getPlaylist(timeline.v1.TimelineOuterClass.GetPlaylistRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetPlaylistResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPlaylistMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DownloadSegment streams one segment of a streamable file. Permission: timeline:entry:read, and as DownloadFile.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    public void downloadSegment(timeline.v1.TimelineOuterClass.DownloadSegmentRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.FileChunk> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getDownloadSegmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteEventFile removes a file of an event. Permission: timeline:entry:write.
     * </pre>
     */
    public void deleteEventFile(timeline.v1.TimelineOuterClass.DeleteEventFileRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteEventFileResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteEventFileMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetUploadSettings tells the limits of video and audio uploads. Permission: timeline:entry:read.
     * </pre>
     */
    public void getUploadSettings(timeline.v1.TimelineOuterClass.GetUploadSettingsRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetUploadSettingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetUploadSettingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateVideoUpload reserves a video (or, with kind "audio", an audio) file of an event and answers where the browser
     * uploads the original; idempotent on the id. The other calls of video uploads serve audio too. Permission: timeline:entry:write.
     * </pre>
     */
    public void createVideoUpload(timeline.v1.TimelineOuterClass.CreateVideoUploadRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreateVideoUploadResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateVideoUploadMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RequestVideoPreview asks for a copy the browser can play, to choose the part to keep. Permission: timeline:entry:write.
     * </pre>
     */
    public void requestVideoPreview(timeline.v1.TimelineOuterClass.RequestVideoPreviewRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.RequestVideoPreviewResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRequestVideoPreviewMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CompleteVideoUpload says which part of the uploaded video to keep (audio is kept whole: no start, no duration). The clip becomes a file of the event once it is
     * made. Permission: timeline:entry:write.
     * </pre>
     */
    public void completeVideoUpload(timeline.v1.TimelineOuterClass.CompleteVideoUploadRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CompleteVideoUploadResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCompleteVideoUploadMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteVideoUpload gives up a video that is not a file yet; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    public void deleteVideoUpload(timeline.v1.TimelineOuterClass.DeleteVideoUploadRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteVideoUploadResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteVideoUploadMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListSharing returns who a timeline or an event is shared with. Permission: timeline:entry:read.
     * </pre>
     */
    public void listSharing(timeline.v1.TimelineOuterClass.ListSharingRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListSharingResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListSharingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AddGrant shares a timeline or an event with a family or a person; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    public void addGrant(timeline.v1.TimelineOuterClass.AddGrantRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.AddGrantResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddGrantMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateGrantRole changes the role of a grant of a timeline. Permission: timeline:entry:write.
     * </pre>
     */
    public void updateGrantRole(timeline.v1.TimelineOuterClass.UpdateGrantRoleRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UpdateGrantRoleResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateGrantRoleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RevokeGrant takes a grant back; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    public void revokeGrant(timeline.v1.TimelineOuterClass.RevokeGrantRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.RevokeGrantResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRevokeGrantMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetEventMode sets inherit, private or extra; leaving extra revokes the grants and links of the event.
     * Permission: timeline:entry:write.
     * </pre>
     */
    public void setEventMode(timeline.v1.TimelineOuterClass.SetEventModeRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.SetEventModeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetEventModeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreatePublicLink makes a link (owner; an event must be in mode extra). The token is returned once.
     * Permission: timeline:entry:write.
     * </pre>
     */
    public void createPublicLink(timeline.v1.TimelineOuterClass.CreatePublicLinkRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreatePublicLinkResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreatePublicLinkMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RevokePublicLink stops a link; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    public void revokePublicLink(timeline.v1.TimelineOuterClass.RevokePublicLinkRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.RevokePublicLinkResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRevokePublicLinkMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListSharedWithMe lists the timelines and the single events shared with the caller. Permission: timeline:entry:read.
     * </pre>
     */
    public void listSharedWithMe(timeline.v1.TimelineOuterClass.ListSharedWithMeRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListSharedWithMeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListSharedWithMeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetPublicResource reads what a public link shows. It is called by the gateway for the anonymous request, so it
     * takes a service token and refuses user tokens. NOT_FOUND when the link is unknown, revoked or expired.
     * </pre>
     */
    public void getPublicResource(timeline.v1.TimelineOuterClass.GetPublicResourceRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetPublicResourceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPublicResourceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DownloadPublicFile streams a file through a public link with include_files; same caller as GetPublicResource.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    public void downloadPublicFile(timeline.v1.TimelineOuterClass.DownloadPublicFileRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.FileChunk> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getDownloadPublicFileMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetPublicPlaylist is GetPlaylist through a public link with include_files.
     * </pre>
     */
    public void getPublicPlaylist(timeline.v1.TimelineOuterClass.GetPublicPlaylistRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetPublicPlaylistResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPublicPlaylistMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DownloadPublicSegment is DownloadSegment through a public link with include_files.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    public void downloadPublicSegment(timeline.v1.TimelineOuterClass.DownloadPublicSegmentRequest request,
        io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.FileChunk> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getDownloadPublicSegmentMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service TimelineService.
   * <pre>
   * TimelineService keeps the milestones of a life: a person owns timelines, a timeline holds events with notes,
   * photos and documents. A whole timeline, or one event of it, can be shared with a family workspace, with a person
   * (invited by e-mail) or with a public link. Nothing here names a workspace: a timeline belongs to its owner.
   * Who may do what: the owner of a timeline does everything; an editor adds events, changes the events they see and
   * deletes the ones they made; a viewer reads. A caller who may not see a thing gets NOT_FOUND, as if it did not
   * exist. Public links are anonymous: GetPublicResource and DownloadPublicFile take the service token of the gateway.
   * </pre>
   */
  public static final class TimelineServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<TimelineServiceBlockingStub> {
    private TimelineServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TimelineServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TimelineServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListTimelines lists the own timelines (a default one is made for a user who has none) and those shared with
     * the caller. Permission: timeline:entry:read.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.ListTimelinesResponse listTimelines(timeline.v1.TimelineOuterClass.ListTimelinesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListTimelinesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetTimeline returns one timeline the caller may view. Permission: timeline:entry:read.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.GetTimelineResponse getTimeline(timeline.v1.TimelineOuterClass.GetTimelineRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTimelineMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateTimeline adds a timeline; idempotent on the id the client made. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.CreateTimelineResponse createTimeline(timeline.v1.TimelineOuterClass.CreateTimelineRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTimelineMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateTimeline renames a timeline (owner). Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.UpdateTimelineResponse updateTimeline(timeline.v1.TimelineOuterClass.UpdateTimelineRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTimelineMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteTimeline deletes a timeline with its events and files (owner). Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.DeleteTimelineResponse deleteTimeline(timeline.v1.TimelineOuterClass.DeleteTimelineRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteTimelineMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListEvents lists the events of a timeline, newest first, for a caller who may view the timeline (a person who
     * was only given single events uses ListSharedWithMe and GetEvent). Permission: timeline:entry:read.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.ListEventsResponse listEvents(timeline.v1.TimelineOuterClass.ListEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListTimelineYears counts the events of a timeline by year and month, the newest first, for a caller who may view
     * the timeline. Only events the caller may view are counted. Permission: timeline:entry:read.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.ListTimelineYearsResponse listTimelineYears(timeline.v1.TimelineOuterClass.ListTimelineYearsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListTimelineYearsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetEvent returns one event the caller may view. Permission: timeline:entry:read.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.GetEventResponse getEvent(timeline.v1.TimelineOuterClass.GetEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetEventMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateEvent adds an event; idempotent on the id. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.CreateEventResponse createEvent(timeline.v1.TimelineOuterClass.CreateEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateEventMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateEvent changes an event; a stale expected_version is ABORTED. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.UpdateEventResponse updateEvent(timeline.v1.TimelineOuterClass.UpdateEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateEventMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteEvent deletes an event and its files. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.DeleteEventResponse deleteEvent(timeline.v1.TimelineOuterClass.DeleteEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteEventMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListCategories lists the system categories and those of the caller. Permission: timeline:entry:read.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.ListCategoriesResponse listCategories(timeline.v1.TimelineOuterClass.ListCategoriesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListCategoriesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateCategory adds a category of the caller. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.CreateCategoryResponse createCategory(timeline.v1.TimelineOuterClass.CreateCategoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateCategoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteCategory removes a category of the caller; its events move to "other". Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.DeleteCategoryResponse deleteCategory(timeline.v1.TimelineOuterClass.DeleteCategoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteCategoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListEventFiles lists the files of an event. Permission: timeline:entry:read.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.ListEventFilesResponse listEventFiles(timeline.v1.TimelineOuterClass.ListEventFilesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListEventFilesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DownloadFile streams a file (or its thumbnail) of an event the caller may view. Permission: timeline:entry:read.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    public java.util.Iterator<timeline.v1.TimelineOuterClass.FileChunk> downloadFile(
        timeline.v1.TimelineOuterClass.DownloadFileRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getDownloadFileMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetPlaylist tells the segments of a streamable file, for a player that fetches them one at a time.
     * Permission: timeline:entry:read, and as DownloadFile.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.GetPlaylistResponse getPlaylist(timeline.v1.TimelineOuterClass.GetPlaylistRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPlaylistMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DownloadSegment streams one segment of a streamable file. Permission: timeline:entry:read, and as DownloadFile.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    public java.util.Iterator<timeline.v1.TimelineOuterClass.FileChunk> downloadSegment(
        timeline.v1.TimelineOuterClass.DownloadSegmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getDownloadSegmentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteEventFile removes a file of an event. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.DeleteEventFileResponse deleteEventFile(timeline.v1.TimelineOuterClass.DeleteEventFileRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteEventFileMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetUploadSettings tells the limits of video and audio uploads. Permission: timeline:entry:read.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.GetUploadSettingsResponse getUploadSettings(timeline.v1.TimelineOuterClass.GetUploadSettingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetUploadSettingsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateVideoUpload reserves a video (or, with kind "audio", an audio) file of an event and answers where the browser
     * uploads the original; idempotent on the id. The other calls of video uploads serve audio too. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.CreateVideoUploadResponse createVideoUpload(timeline.v1.TimelineOuterClass.CreateVideoUploadRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateVideoUploadMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RequestVideoPreview asks for a copy the browser can play, to choose the part to keep. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.RequestVideoPreviewResponse requestVideoPreview(timeline.v1.TimelineOuterClass.RequestVideoPreviewRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRequestVideoPreviewMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CompleteVideoUpload says which part of the uploaded video to keep (audio is kept whole: no start, no duration). The clip becomes a file of the event once it is
     * made. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.CompleteVideoUploadResponse completeVideoUpload(timeline.v1.TimelineOuterClass.CompleteVideoUploadRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCompleteVideoUploadMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteVideoUpload gives up a video that is not a file yet; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.DeleteVideoUploadResponse deleteVideoUpload(timeline.v1.TimelineOuterClass.DeleteVideoUploadRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteVideoUploadMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListSharing returns who a timeline or an event is shared with. Permission: timeline:entry:read.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.ListSharingResponse listSharing(timeline.v1.TimelineOuterClass.ListSharingRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListSharingMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AddGrant shares a timeline or an event with a family or a person; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.AddGrantResponse addGrant(timeline.v1.TimelineOuterClass.AddGrantRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddGrantMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateGrantRole changes the role of a grant of a timeline. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.UpdateGrantRoleResponse updateGrantRole(timeline.v1.TimelineOuterClass.UpdateGrantRoleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateGrantRoleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RevokeGrant takes a grant back; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.RevokeGrantResponse revokeGrant(timeline.v1.TimelineOuterClass.RevokeGrantRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRevokeGrantMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetEventMode sets inherit, private or extra; leaving extra revokes the grants and links of the event.
     * Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.SetEventModeResponse setEventMode(timeline.v1.TimelineOuterClass.SetEventModeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetEventModeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreatePublicLink makes a link (owner; an event must be in mode extra). The token is returned once.
     * Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.CreatePublicLinkResponse createPublicLink(timeline.v1.TimelineOuterClass.CreatePublicLinkRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreatePublicLinkMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RevokePublicLink stops a link; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.RevokePublicLinkResponse revokePublicLink(timeline.v1.TimelineOuterClass.RevokePublicLinkRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRevokePublicLinkMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListSharedWithMe lists the timelines and the single events shared with the caller. Permission: timeline:entry:read.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.ListSharedWithMeResponse listSharedWithMe(timeline.v1.TimelineOuterClass.ListSharedWithMeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListSharedWithMeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetPublicResource reads what a public link shows. It is called by the gateway for the anonymous request, so it
     * takes a service token and refuses user tokens. NOT_FOUND when the link is unknown, revoked or expired.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.GetPublicResourceResponse getPublicResource(timeline.v1.TimelineOuterClass.GetPublicResourceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPublicResourceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DownloadPublicFile streams a file through a public link with include_files; same caller as GetPublicResource.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    public java.util.Iterator<timeline.v1.TimelineOuterClass.FileChunk> downloadPublicFile(
        timeline.v1.TimelineOuterClass.DownloadPublicFileRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getDownloadPublicFileMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetPublicPlaylist is GetPlaylist through a public link with include_files.
     * </pre>
     */
    public timeline.v1.TimelineOuterClass.GetPublicPlaylistResponse getPublicPlaylist(timeline.v1.TimelineOuterClass.GetPublicPlaylistRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPublicPlaylistMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DownloadPublicSegment is DownloadSegment through a public link with include_files.
     * buf:lint:ignore RPC_RESPONSE_STANDARD_NAME
     * buf:lint:ignore RPC_REQUEST_RESPONSE_UNIQUE
     * </pre>
     */
    public java.util.Iterator<timeline.v1.TimelineOuterClass.FileChunk> downloadPublicSegment(
        timeline.v1.TimelineOuterClass.DownloadPublicSegmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getDownloadPublicSegmentMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service TimelineService.
   * <pre>
   * TimelineService keeps the milestones of a life: a person owns timelines, a timeline holds events with notes,
   * photos and documents. A whole timeline, or one event of it, can be shared with a family workspace, with a person
   * (invited by e-mail) or with a public link. Nothing here names a workspace: a timeline belongs to its owner.
   * Who may do what: the owner of a timeline does everything; an editor adds events, changes the events they see and
   * deletes the ones they made; a viewer reads. A caller who may not see a thing gets NOT_FOUND, as if it did not
   * exist. Public links are anonymous: GetPublicResource and DownloadPublicFile take the service token of the gateway.
   * </pre>
   */
  public static final class TimelineServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<TimelineServiceFutureStub> {
    private TimelineServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TimelineServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TimelineServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListTimelines lists the own timelines (a default one is made for a user who has none) and those shared with
     * the caller. Permission: timeline:entry:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.ListTimelinesResponse> listTimelines(
        timeline.v1.TimelineOuterClass.ListTimelinesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListTimelinesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetTimeline returns one timeline the caller may view. Permission: timeline:entry:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.GetTimelineResponse> getTimeline(
        timeline.v1.TimelineOuterClass.GetTimelineRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTimelineMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateTimeline adds a timeline; idempotent on the id the client made. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.CreateTimelineResponse> createTimeline(
        timeline.v1.TimelineOuterClass.CreateTimelineRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTimelineMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateTimeline renames a timeline (owner). Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.UpdateTimelineResponse> updateTimeline(
        timeline.v1.TimelineOuterClass.UpdateTimelineRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTimelineMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteTimeline deletes a timeline with its events and files (owner). Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.DeleteTimelineResponse> deleteTimeline(
        timeline.v1.TimelineOuterClass.DeleteTimelineRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteTimelineMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListEvents lists the events of a timeline, newest first, for a caller who may view the timeline (a person who
     * was only given single events uses ListSharedWithMe and GetEvent). Permission: timeline:entry:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.ListEventsResponse> listEvents(
        timeline.v1.TimelineOuterClass.ListEventsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListEventsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListTimelineYears counts the events of a timeline by year and month, the newest first, for a caller who may view
     * the timeline. Only events the caller may view are counted. Permission: timeline:entry:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.ListTimelineYearsResponse> listTimelineYears(
        timeline.v1.TimelineOuterClass.ListTimelineYearsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListTimelineYearsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetEvent returns one event the caller may view. Permission: timeline:entry:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.GetEventResponse> getEvent(
        timeline.v1.TimelineOuterClass.GetEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetEventMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateEvent adds an event; idempotent on the id. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.CreateEventResponse> createEvent(
        timeline.v1.TimelineOuterClass.CreateEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateEventMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateEvent changes an event; a stale expected_version is ABORTED. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.UpdateEventResponse> updateEvent(
        timeline.v1.TimelineOuterClass.UpdateEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateEventMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteEvent deletes an event and its files. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.DeleteEventResponse> deleteEvent(
        timeline.v1.TimelineOuterClass.DeleteEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteEventMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListCategories lists the system categories and those of the caller. Permission: timeline:entry:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.ListCategoriesResponse> listCategories(
        timeline.v1.TimelineOuterClass.ListCategoriesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListCategoriesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateCategory adds a category of the caller. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.CreateCategoryResponse> createCategory(
        timeline.v1.TimelineOuterClass.CreateCategoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateCategoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteCategory removes a category of the caller; its events move to "other". Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.DeleteCategoryResponse> deleteCategory(
        timeline.v1.TimelineOuterClass.DeleteCategoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteCategoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListEventFiles lists the files of an event. Permission: timeline:entry:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.ListEventFilesResponse> listEventFiles(
        timeline.v1.TimelineOuterClass.ListEventFilesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListEventFilesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetPlaylist tells the segments of a streamable file, for a player that fetches them one at a time.
     * Permission: timeline:entry:read, and as DownloadFile.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.GetPlaylistResponse> getPlaylist(
        timeline.v1.TimelineOuterClass.GetPlaylistRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPlaylistMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteEventFile removes a file of an event. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.DeleteEventFileResponse> deleteEventFile(
        timeline.v1.TimelineOuterClass.DeleteEventFileRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteEventFileMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetUploadSettings tells the limits of video and audio uploads. Permission: timeline:entry:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.GetUploadSettingsResponse> getUploadSettings(
        timeline.v1.TimelineOuterClass.GetUploadSettingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetUploadSettingsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateVideoUpload reserves a video (or, with kind "audio", an audio) file of an event and answers where the browser
     * uploads the original; idempotent on the id. The other calls of video uploads serve audio too. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.CreateVideoUploadResponse> createVideoUpload(
        timeline.v1.TimelineOuterClass.CreateVideoUploadRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateVideoUploadMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RequestVideoPreview asks for a copy the browser can play, to choose the part to keep. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.RequestVideoPreviewResponse> requestVideoPreview(
        timeline.v1.TimelineOuterClass.RequestVideoPreviewRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRequestVideoPreviewMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CompleteVideoUpload says which part of the uploaded video to keep (audio is kept whole: no start, no duration). The clip becomes a file of the event once it is
     * made. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.CompleteVideoUploadResponse> completeVideoUpload(
        timeline.v1.TimelineOuterClass.CompleteVideoUploadRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCompleteVideoUploadMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteVideoUpload gives up a video that is not a file yet; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.DeleteVideoUploadResponse> deleteVideoUpload(
        timeline.v1.TimelineOuterClass.DeleteVideoUploadRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteVideoUploadMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListSharing returns who a timeline or an event is shared with. Permission: timeline:entry:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.ListSharingResponse> listSharing(
        timeline.v1.TimelineOuterClass.ListSharingRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListSharingMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AddGrant shares a timeline or an event with a family or a person; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.AddGrantResponse> addGrant(
        timeline.v1.TimelineOuterClass.AddGrantRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddGrantMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateGrantRole changes the role of a grant of a timeline. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.UpdateGrantRoleResponse> updateGrantRole(
        timeline.v1.TimelineOuterClass.UpdateGrantRoleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateGrantRoleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RevokeGrant takes a grant back; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.RevokeGrantResponse> revokeGrant(
        timeline.v1.TimelineOuterClass.RevokeGrantRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRevokeGrantMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetEventMode sets inherit, private or extra; leaving extra revokes the grants and links of the event.
     * Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.SetEventModeResponse> setEventMode(
        timeline.v1.TimelineOuterClass.SetEventModeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetEventModeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreatePublicLink makes a link (owner; an event must be in mode extra). The token is returned once.
     * Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.CreatePublicLinkResponse> createPublicLink(
        timeline.v1.TimelineOuterClass.CreatePublicLinkRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreatePublicLinkMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RevokePublicLink stops a link; idempotent. Permission: timeline:entry:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.RevokePublicLinkResponse> revokePublicLink(
        timeline.v1.TimelineOuterClass.RevokePublicLinkRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRevokePublicLinkMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListSharedWithMe lists the timelines and the single events shared with the caller. Permission: timeline:entry:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.ListSharedWithMeResponse> listSharedWithMe(
        timeline.v1.TimelineOuterClass.ListSharedWithMeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListSharedWithMeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetPublicResource reads what a public link shows. It is called by the gateway for the anonymous request, so it
     * takes a service token and refuses user tokens. NOT_FOUND when the link is unknown, revoked or expired.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.GetPublicResourceResponse> getPublicResource(
        timeline.v1.TimelineOuterClass.GetPublicResourceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPublicResourceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetPublicPlaylist is GetPlaylist through a public link with include_files.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<timeline.v1.TimelineOuterClass.GetPublicPlaylistResponse> getPublicPlaylist(
        timeline.v1.TimelineOuterClass.GetPublicPlaylistRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPublicPlaylistMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_TIMELINES = 0;
  private static final int METHODID_GET_TIMELINE = 1;
  private static final int METHODID_CREATE_TIMELINE = 2;
  private static final int METHODID_UPDATE_TIMELINE = 3;
  private static final int METHODID_DELETE_TIMELINE = 4;
  private static final int METHODID_LIST_EVENTS = 5;
  private static final int METHODID_LIST_TIMELINE_YEARS = 6;
  private static final int METHODID_GET_EVENT = 7;
  private static final int METHODID_CREATE_EVENT = 8;
  private static final int METHODID_UPDATE_EVENT = 9;
  private static final int METHODID_DELETE_EVENT = 10;
  private static final int METHODID_LIST_CATEGORIES = 11;
  private static final int METHODID_CREATE_CATEGORY = 12;
  private static final int METHODID_DELETE_CATEGORY = 13;
  private static final int METHODID_LIST_EVENT_FILES = 14;
  private static final int METHODID_DOWNLOAD_FILE = 15;
  private static final int METHODID_GET_PLAYLIST = 16;
  private static final int METHODID_DOWNLOAD_SEGMENT = 17;
  private static final int METHODID_DELETE_EVENT_FILE = 18;
  private static final int METHODID_GET_UPLOAD_SETTINGS = 19;
  private static final int METHODID_CREATE_VIDEO_UPLOAD = 20;
  private static final int METHODID_REQUEST_VIDEO_PREVIEW = 21;
  private static final int METHODID_COMPLETE_VIDEO_UPLOAD = 22;
  private static final int METHODID_DELETE_VIDEO_UPLOAD = 23;
  private static final int METHODID_LIST_SHARING = 24;
  private static final int METHODID_ADD_GRANT = 25;
  private static final int METHODID_UPDATE_GRANT_ROLE = 26;
  private static final int METHODID_REVOKE_GRANT = 27;
  private static final int METHODID_SET_EVENT_MODE = 28;
  private static final int METHODID_CREATE_PUBLIC_LINK = 29;
  private static final int METHODID_REVOKE_PUBLIC_LINK = 30;
  private static final int METHODID_LIST_SHARED_WITH_ME = 31;
  private static final int METHODID_GET_PUBLIC_RESOURCE = 32;
  private static final int METHODID_DOWNLOAD_PUBLIC_FILE = 33;
  private static final int METHODID_GET_PUBLIC_PLAYLIST = 34;
  private static final int METHODID_DOWNLOAD_PUBLIC_SEGMENT = 35;
  private static final int METHODID_UPLOAD_FILE = 36;
  private static final int METHODID_SET_VIDEO_POSTER = 37;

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
        case METHODID_LIST_TIMELINES:
          serviceImpl.listTimelines((timeline.v1.TimelineOuterClass.ListTimelinesRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListTimelinesResponse>) responseObserver);
          break;
        case METHODID_GET_TIMELINE:
          serviceImpl.getTimeline((timeline.v1.TimelineOuterClass.GetTimelineRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetTimelineResponse>) responseObserver);
          break;
        case METHODID_CREATE_TIMELINE:
          serviceImpl.createTimeline((timeline.v1.TimelineOuterClass.CreateTimelineRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreateTimelineResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TIMELINE:
          serviceImpl.updateTimeline((timeline.v1.TimelineOuterClass.UpdateTimelineRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UpdateTimelineResponse>) responseObserver);
          break;
        case METHODID_DELETE_TIMELINE:
          serviceImpl.deleteTimeline((timeline.v1.TimelineOuterClass.DeleteTimelineRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteTimelineResponse>) responseObserver);
          break;
        case METHODID_LIST_EVENTS:
          serviceImpl.listEvents((timeline.v1.TimelineOuterClass.ListEventsRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListEventsResponse>) responseObserver);
          break;
        case METHODID_LIST_TIMELINE_YEARS:
          serviceImpl.listTimelineYears((timeline.v1.TimelineOuterClass.ListTimelineYearsRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListTimelineYearsResponse>) responseObserver);
          break;
        case METHODID_GET_EVENT:
          serviceImpl.getEvent((timeline.v1.TimelineOuterClass.GetEventRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetEventResponse>) responseObserver);
          break;
        case METHODID_CREATE_EVENT:
          serviceImpl.createEvent((timeline.v1.TimelineOuterClass.CreateEventRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreateEventResponse>) responseObserver);
          break;
        case METHODID_UPDATE_EVENT:
          serviceImpl.updateEvent((timeline.v1.TimelineOuterClass.UpdateEventRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UpdateEventResponse>) responseObserver);
          break;
        case METHODID_DELETE_EVENT:
          serviceImpl.deleteEvent((timeline.v1.TimelineOuterClass.DeleteEventRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteEventResponse>) responseObserver);
          break;
        case METHODID_LIST_CATEGORIES:
          serviceImpl.listCategories((timeline.v1.TimelineOuterClass.ListCategoriesRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListCategoriesResponse>) responseObserver);
          break;
        case METHODID_CREATE_CATEGORY:
          serviceImpl.createCategory((timeline.v1.TimelineOuterClass.CreateCategoryRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreateCategoryResponse>) responseObserver);
          break;
        case METHODID_DELETE_CATEGORY:
          serviceImpl.deleteCategory((timeline.v1.TimelineOuterClass.DeleteCategoryRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteCategoryResponse>) responseObserver);
          break;
        case METHODID_LIST_EVENT_FILES:
          serviceImpl.listEventFiles((timeline.v1.TimelineOuterClass.ListEventFilesRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListEventFilesResponse>) responseObserver);
          break;
        case METHODID_DOWNLOAD_FILE:
          serviceImpl.downloadFile((timeline.v1.TimelineOuterClass.DownloadFileRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.FileChunk>) responseObserver);
          break;
        case METHODID_GET_PLAYLIST:
          serviceImpl.getPlaylist((timeline.v1.TimelineOuterClass.GetPlaylistRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetPlaylistResponse>) responseObserver);
          break;
        case METHODID_DOWNLOAD_SEGMENT:
          serviceImpl.downloadSegment((timeline.v1.TimelineOuterClass.DownloadSegmentRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.FileChunk>) responseObserver);
          break;
        case METHODID_DELETE_EVENT_FILE:
          serviceImpl.deleteEventFile((timeline.v1.TimelineOuterClass.DeleteEventFileRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteEventFileResponse>) responseObserver);
          break;
        case METHODID_GET_UPLOAD_SETTINGS:
          serviceImpl.getUploadSettings((timeline.v1.TimelineOuterClass.GetUploadSettingsRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetUploadSettingsResponse>) responseObserver);
          break;
        case METHODID_CREATE_VIDEO_UPLOAD:
          serviceImpl.createVideoUpload((timeline.v1.TimelineOuterClass.CreateVideoUploadRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreateVideoUploadResponse>) responseObserver);
          break;
        case METHODID_REQUEST_VIDEO_PREVIEW:
          serviceImpl.requestVideoPreview((timeline.v1.TimelineOuterClass.RequestVideoPreviewRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.RequestVideoPreviewResponse>) responseObserver);
          break;
        case METHODID_COMPLETE_VIDEO_UPLOAD:
          serviceImpl.completeVideoUpload((timeline.v1.TimelineOuterClass.CompleteVideoUploadRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CompleteVideoUploadResponse>) responseObserver);
          break;
        case METHODID_DELETE_VIDEO_UPLOAD:
          serviceImpl.deleteVideoUpload((timeline.v1.TimelineOuterClass.DeleteVideoUploadRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.DeleteVideoUploadResponse>) responseObserver);
          break;
        case METHODID_LIST_SHARING:
          serviceImpl.listSharing((timeline.v1.TimelineOuterClass.ListSharingRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListSharingResponse>) responseObserver);
          break;
        case METHODID_ADD_GRANT:
          serviceImpl.addGrant((timeline.v1.TimelineOuterClass.AddGrantRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.AddGrantResponse>) responseObserver);
          break;
        case METHODID_UPDATE_GRANT_ROLE:
          serviceImpl.updateGrantRole((timeline.v1.TimelineOuterClass.UpdateGrantRoleRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UpdateGrantRoleResponse>) responseObserver);
          break;
        case METHODID_REVOKE_GRANT:
          serviceImpl.revokeGrant((timeline.v1.TimelineOuterClass.RevokeGrantRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.RevokeGrantResponse>) responseObserver);
          break;
        case METHODID_SET_EVENT_MODE:
          serviceImpl.setEventMode((timeline.v1.TimelineOuterClass.SetEventModeRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.SetEventModeResponse>) responseObserver);
          break;
        case METHODID_CREATE_PUBLIC_LINK:
          serviceImpl.createPublicLink((timeline.v1.TimelineOuterClass.CreatePublicLinkRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.CreatePublicLinkResponse>) responseObserver);
          break;
        case METHODID_REVOKE_PUBLIC_LINK:
          serviceImpl.revokePublicLink((timeline.v1.TimelineOuterClass.RevokePublicLinkRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.RevokePublicLinkResponse>) responseObserver);
          break;
        case METHODID_LIST_SHARED_WITH_ME:
          serviceImpl.listSharedWithMe((timeline.v1.TimelineOuterClass.ListSharedWithMeRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.ListSharedWithMeResponse>) responseObserver);
          break;
        case METHODID_GET_PUBLIC_RESOURCE:
          serviceImpl.getPublicResource((timeline.v1.TimelineOuterClass.GetPublicResourceRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetPublicResourceResponse>) responseObserver);
          break;
        case METHODID_DOWNLOAD_PUBLIC_FILE:
          serviceImpl.downloadPublicFile((timeline.v1.TimelineOuterClass.DownloadPublicFileRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.FileChunk>) responseObserver);
          break;
        case METHODID_GET_PUBLIC_PLAYLIST:
          serviceImpl.getPublicPlaylist((timeline.v1.TimelineOuterClass.GetPublicPlaylistRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.GetPublicPlaylistResponse>) responseObserver);
          break;
        case METHODID_DOWNLOAD_PUBLIC_SEGMENT:
          serviceImpl.downloadPublicSegment((timeline.v1.TimelineOuterClass.DownloadPublicSegmentRequest) request,
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.FileChunk>) responseObserver);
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
        case METHODID_UPLOAD_FILE:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.uploadFile(
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.UploadFileResponse>) responseObserver);
        case METHODID_SET_VIDEO_POSTER:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.setVideoPoster(
              (io.grpc.stub.StreamObserver<timeline.v1.TimelineOuterClass.SetVideoPosterResponse>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getListTimelinesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.ListTimelinesRequest,
              timeline.v1.TimelineOuterClass.ListTimelinesResponse>(
                service, METHODID_LIST_TIMELINES)))
        .addMethod(
          getGetTimelineMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.GetTimelineRequest,
              timeline.v1.TimelineOuterClass.GetTimelineResponse>(
                service, METHODID_GET_TIMELINE)))
        .addMethod(
          getCreateTimelineMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.CreateTimelineRequest,
              timeline.v1.TimelineOuterClass.CreateTimelineResponse>(
                service, METHODID_CREATE_TIMELINE)))
        .addMethod(
          getUpdateTimelineMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.UpdateTimelineRequest,
              timeline.v1.TimelineOuterClass.UpdateTimelineResponse>(
                service, METHODID_UPDATE_TIMELINE)))
        .addMethod(
          getDeleteTimelineMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.DeleteTimelineRequest,
              timeline.v1.TimelineOuterClass.DeleteTimelineResponse>(
                service, METHODID_DELETE_TIMELINE)))
        .addMethod(
          getListEventsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.ListEventsRequest,
              timeline.v1.TimelineOuterClass.ListEventsResponse>(
                service, METHODID_LIST_EVENTS)))
        .addMethod(
          getListTimelineYearsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.ListTimelineYearsRequest,
              timeline.v1.TimelineOuterClass.ListTimelineYearsResponse>(
                service, METHODID_LIST_TIMELINE_YEARS)))
        .addMethod(
          getGetEventMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.GetEventRequest,
              timeline.v1.TimelineOuterClass.GetEventResponse>(
                service, METHODID_GET_EVENT)))
        .addMethod(
          getCreateEventMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.CreateEventRequest,
              timeline.v1.TimelineOuterClass.CreateEventResponse>(
                service, METHODID_CREATE_EVENT)))
        .addMethod(
          getUpdateEventMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.UpdateEventRequest,
              timeline.v1.TimelineOuterClass.UpdateEventResponse>(
                service, METHODID_UPDATE_EVENT)))
        .addMethod(
          getDeleteEventMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.DeleteEventRequest,
              timeline.v1.TimelineOuterClass.DeleteEventResponse>(
                service, METHODID_DELETE_EVENT)))
        .addMethod(
          getListCategoriesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.ListCategoriesRequest,
              timeline.v1.TimelineOuterClass.ListCategoriesResponse>(
                service, METHODID_LIST_CATEGORIES)))
        .addMethod(
          getCreateCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.CreateCategoryRequest,
              timeline.v1.TimelineOuterClass.CreateCategoryResponse>(
                service, METHODID_CREATE_CATEGORY)))
        .addMethod(
          getDeleteCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.DeleteCategoryRequest,
              timeline.v1.TimelineOuterClass.DeleteCategoryResponse>(
                service, METHODID_DELETE_CATEGORY)))
        .addMethod(
          getUploadFileMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.UploadFileRequest,
              timeline.v1.TimelineOuterClass.UploadFileResponse>(
                service, METHODID_UPLOAD_FILE)))
        .addMethod(
          getListEventFilesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.ListEventFilesRequest,
              timeline.v1.TimelineOuterClass.ListEventFilesResponse>(
                service, METHODID_LIST_EVENT_FILES)))
        .addMethod(
          getSetVideoPosterMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.SetVideoPosterRequest,
              timeline.v1.TimelineOuterClass.SetVideoPosterResponse>(
                service, METHODID_SET_VIDEO_POSTER)))
        .addMethod(
          getDownloadFileMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.DownloadFileRequest,
              timeline.v1.TimelineOuterClass.FileChunk>(
                service, METHODID_DOWNLOAD_FILE)))
        .addMethod(
          getGetPlaylistMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.GetPlaylistRequest,
              timeline.v1.TimelineOuterClass.GetPlaylistResponse>(
                service, METHODID_GET_PLAYLIST)))
        .addMethod(
          getDownloadSegmentMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.DownloadSegmentRequest,
              timeline.v1.TimelineOuterClass.FileChunk>(
                service, METHODID_DOWNLOAD_SEGMENT)))
        .addMethod(
          getDeleteEventFileMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.DeleteEventFileRequest,
              timeline.v1.TimelineOuterClass.DeleteEventFileResponse>(
                service, METHODID_DELETE_EVENT_FILE)))
        .addMethod(
          getGetUploadSettingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.GetUploadSettingsRequest,
              timeline.v1.TimelineOuterClass.GetUploadSettingsResponse>(
                service, METHODID_GET_UPLOAD_SETTINGS)))
        .addMethod(
          getCreateVideoUploadMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.CreateVideoUploadRequest,
              timeline.v1.TimelineOuterClass.CreateVideoUploadResponse>(
                service, METHODID_CREATE_VIDEO_UPLOAD)))
        .addMethod(
          getRequestVideoPreviewMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.RequestVideoPreviewRequest,
              timeline.v1.TimelineOuterClass.RequestVideoPreviewResponse>(
                service, METHODID_REQUEST_VIDEO_PREVIEW)))
        .addMethod(
          getCompleteVideoUploadMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.CompleteVideoUploadRequest,
              timeline.v1.TimelineOuterClass.CompleteVideoUploadResponse>(
                service, METHODID_COMPLETE_VIDEO_UPLOAD)))
        .addMethod(
          getDeleteVideoUploadMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.DeleteVideoUploadRequest,
              timeline.v1.TimelineOuterClass.DeleteVideoUploadResponse>(
                service, METHODID_DELETE_VIDEO_UPLOAD)))
        .addMethod(
          getListSharingMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.ListSharingRequest,
              timeline.v1.TimelineOuterClass.ListSharingResponse>(
                service, METHODID_LIST_SHARING)))
        .addMethod(
          getAddGrantMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.AddGrantRequest,
              timeline.v1.TimelineOuterClass.AddGrantResponse>(
                service, METHODID_ADD_GRANT)))
        .addMethod(
          getUpdateGrantRoleMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.UpdateGrantRoleRequest,
              timeline.v1.TimelineOuterClass.UpdateGrantRoleResponse>(
                service, METHODID_UPDATE_GRANT_ROLE)))
        .addMethod(
          getRevokeGrantMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.RevokeGrantRequest,
              timeline.v1.TimelineOuterClass.RevokeGrantResponse>(
                service, METHODID_REVOKE_GRANT)))
        .addMethod(
          getSetEventModeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.SetEventModeRequest,
              timeline.v1.TimelineOuterClass.SetEventModeResponse>(
                service, METHODID_SET_EVENT_MODE)))
        .addMethod(
          getCreatePublicLinkMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.CreatePublicLinkRequest,
              timeline.v1.TimelineOuterClass.CreatePublicLinkResponse>(
                service, METHODID_CREATE_PUBLIC_LINK)))
        .addMethod(
          getRevokePublicLinkMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.RevokePublicLinkRequest,
              timeline.v1.TimelineOuterClass.RevokePublicLinkResponse>(
                service, METHODID_REVOKE_PUBLIC_LINK)))
        .addMethod(
          getListSharedWithMeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.ListSharedWithMeRequest,
              timeline.v1.TimelineOuterClass.ListSharedWithMeResponse>(
                service, METHODID_LIST_SHARED_WITH_ME)))
        .addMethod(
          getGetPublicResourceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.GetPublicResourceRequest,
              timeline.v1.TimelineOuterClass.GetPublicResourceResponse>(
                service, METHODID_GET_PUBLIC_RESOURCE)))
        .addMethod(
          getDownloadPublicFileMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.DownloadPublicFileRequest,
              timeline.v1.TimelineOuterClass.FileChunk>(
                service, METHODID_DOWNLOAD_PUBLIC_FILE)))
        .addMethod(
          getGetPublicPlaylistMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.GetPublicPlaylistRequest,
              timeline.v1.TimelineOuterClass.GetPublicPlaylistResponse>(
                service, METHODID_GET_PUBLIC_PLAYLIST)))
        .addMethod(
          getDownloadPublicSegmentMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              timeline.v1.TimelineOuterClass.DownloadPublicSegmentRequest,
              timeline.v1.TimelineOuterClass.FileChunk>(
                service, METHODID_DOWNLOAD_PUBLIC_SEGMENT)))
        .build();
  }

  private static abstract class TimelineServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TimelineServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return timeline.v1.TimelineOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TimelineService");
    }
  }

  private static final class TimelineServiceFileDescriptorSupplier
      extends TimelineServiceBaseDescriptorSupplier {
    TimelineServiceFileDescriptorSupplier() {}
  }

  private static final class TimelineServiceMethodDescriptorSupplier
      extends TimelineServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    TimelineServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (TimelineServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TimelineServiceFileDescriptorSupplier())
              .addMethod(getListTimelinesMethod())
              .addMethod(getGetTimelineMethod())
              .addMethod(getCreateTimelineMethod())
              .addMethod(getUpdateTimelineMethod())
              .addMethod(getDeleteTimelineMethod())
              .addMethod(getListEventsMethod())
              .addMethod(getListTimelineYearsMethod())
              .addMethod(getGetEventMethod())
              .addMethod(getCreateEventMethod())
              .addMethod(getUpdateEventMethod())
              .addMethod(getDeleteEventMethod())
              .addMethod(getListCategoriesMethod())
              .addMethod(getCreateCategoryMethod())
              .addMethod(getDeleteCategoryMethod())
              .addMethod(getUploadFileMethod())
              .addMethod(getListEventFilesMethod())
              .addMethod(getSetVideoPosterMethod())
              .addMethod(getDownloadFileMethod())
              .addMethod(getGetPlaylistMethod())
              .addMethod(getDownloadSegmentMethod())
              .addMethod(getDeleteEventFileMethod())
              .addMethod(getGetUploadSettingsMethod())
              .addMethod(getCreateVideoUploadMethod())
              .addMethod(getRequestVideoPreviewMethod())
              .addMethod(getCompleteVideoUploadMethod())
              .addMethod(getDeleteVideoUploadMethod())
              .addMethod(getListSharingMethod())
              .addMethod(getAddGrantMethod())
              .addMethod(getUpdateGrantRoleMethod())
              .addMethod(getRevokeGrantMethod())
              .addMethod(getSetEventModeMethod())
              .addMethod(getCreatePublicLinkMethod())
              .addMethod(getRevokePublicLinkMethod())
              .addMethod(getListSharedWithMeMethod())
              .addMethod(getGetPublicResourceMethod())
              .addMethod(getDownloadPublicFileMethod())
              .addMethod(getGetPublicPlaylistMethod())
              .addMethod(getDownloadPublicSegmentMethod())
              .build();
        }
      }
    }
    return result;
  }
}
