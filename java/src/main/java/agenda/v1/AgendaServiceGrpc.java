package agenda.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * AgendaService keeps the dates a person or a family wants to remember: birthdays, events, appointments, lessons,
 * reminders, with recurrence (also on the Vietnamese lunar calendar) and reminders that arrive as notifications.
 * Events belong to a workspace (the personal one or a family); every request names a workspace_id and the service
 * checks the membership with the workspace service (a stranger gets NOT_FOUND). Dates are "YYYY-MM-DD" and times
 * "HH:MM", local to the time zone of the event; an all day event has no time.
 * Safety contract of the writes: CreateEvent carries the id (a UUID made by the client) and is idempotent on it; every
 * update carries a required expected_version (ABORTED when stale); delete and the mute are idempotent by state.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: agenda/v1/agenda.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AgendaServiceGrpc {

  private AgendaServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "agenda.v1.AgendaService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.ListEventsRequest,
      agenda.v1.Agenda.ListEventsResponse> getListEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListEvents",
      requestType = agenda.v1.Agenda.ListEventsRequest.class,
      responseType = agenda.v1.Agenda.ListEventsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.ListEventsRequest,
      agenda.v1.Agenda.ListEventsResponse> getListEventsMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.ListEventsRequest, agenda.v1.Agenda.ListEventsResponse> getListEventsMethod;
    if ((getListEventsMethod = AgendaServiceGrpc.getListEventsMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getListEventsMethod = AgendaServiceGrpc.getListEventsMethod) == null) {
          AgendaServiceGrpc.getListEventsMethod = getListEventsMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.ListEventsRequest, agenda.v1.Agenda.ListEventsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.ListEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.ListEventsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("ListEvents"))
              .build();
        }
      }
    }
    return getListEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.GetEventRequest,
      agenda.v1.Agenda.GetEventResponse> getGetEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetEvent",
      requestType = agenda.v1.Agenda.GetEventRequest.class,
      responseType = agenda.v1.Agenda.GetEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.GetEventRequest,
      agenda.v1.Agenda.GetEventResponse> getGetEventMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.GetEventRequest, agenda.v1.Agenda.GetEventResponse> getGetEventMethod;
    if ((getGetEventMethod = AgendaServiceGrpc.getGetEventMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getGetEventMethod = AgendaServiceGrpc.getGetEventMethod) == null) {
          AgendaServiceGrpc.getGetEventMethod = getGetEventMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.GetEventRequest, agenda.v1.Agenda.GetEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.GetEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.GetEventResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("GetEvent"))
              .build();
        }
      }
    }
    return getGetEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.ListUpcomingRequest,
      agenda.v1.Agenda.ListUpcomingResponse> getListUpcomingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListUpcoming",
      requestType = agenda.v1.Agenda.ListUpcomingRequest.class,
      responseType = agenda.v1.Agenda.ListUpcomingResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.ListUpcomingRequest,
      agenda.v1.Agenda.ListUpcomingResponse> getListUpcomingMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.ListUpcomingRequest, agenda.v1.Agenda.ListUpcomingResponse> getListUpcomingMethod;
    if ((getListUpcomingMethod = AgendaServiceGrpc.getListUpcomingMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getListUpcomingMethod = AgendaServiceGrpc.getListUpcomingMethod) == null) {
          AgendaServiceGrpc.getListUpcomingMethod = getListUpcomingMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.ListUpcomingRequest, agenda.v1.Agenda.ListUpcomingResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListUpcoming"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.ListUpcomingRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.ListUpcomingResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("ListUpcoming"))
              .build();
        }
      }
    }
    return getListUpcomingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.CreateEventRequest,
      agenda.v1.Agenda.CreateEventResponse> getCreateEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateEvent",
      requestType = agenda.v1.Agenda.CreateEventRequest.class,
      responseType = agenda.v1.Agenda.CreateEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.CreateEventRequest,
      agenda.v1.Agenda.CreateEventResponse> getCreateEventMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.CreateEventRequest, agenda.v1.Agenda.CreateEventResponse> getCreateEventMethod;
    if ((getCreateEventMethod = AgendaServiceGrpc.getCreateEventMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getCreateEventMethod = AgendaServiceGrpc.getCreateEventMethod) == null) {
          AgendaServiceGrpc.getCreateEventMethod = getCreateEventMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.CreateEventRequest, agenda.v1.Agenda.CreateEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.CreateEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.CreateEventResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("CreateEvent"))
              .build();
        }
      }
    }
    return getCreateEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.UpdateEventRequest,
      agenda.v1.Agenda.UpdateEventResponse> getUpdateEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateEvent",
      requestType = agenda.v1.Agenda.UpdateEventRequest.class,
      responseType = agenda.v1.Agenda.UpdateEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.UpdateEventRequest,
      agenda.v1.Agenda.UpdateEventResponse> getUpdateEventMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.UpdateEventRequest, agenda.v1.Agenda.UpdateEventResponse> getUpdateEventMethod;
    if ((getUpdateEventMethod = AgendaServiceGrpc.getUpdateEventMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getUpdateEventMethod = AgendaServiceGrpc.getUpdateEventMethod) == null) {
          AgendaServiceGrpc.getUpdateEventMethod = getUpdateEventMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.UpdateEventRequest, agenda.v1.Agenda.UpdateEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.UpdateEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.UpdateEventResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("UpdateEvent"))
              .build();
        }
      }
    }
    return getUpdateEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteEventRequest,
      agenda.v1.Agenda.DeleteEventResponse> getDeleteEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteEvent",
      requestType = agenda.v1.Agenda.DeleteEventRequest.class,
      responseType = agenda.v1.Agenda.DeleteEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteEventRequest,
      agenda.v1.Agenda.DeleteEventResponse> getDeleteEventMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteEventRequest, agenda.v1.Agenda.DeleteEventResponse> getDeleteEventMethod;
    if ((getDeleteEventMethod = AgendaServiceGrpc.getDeleteEventMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getDeleteEventMethod = AgendaServiceGrpc.getDeleteEventMethod) == null) {
          AgendaServiceGrpc.getDeleteEventMethod = getDeleteEventMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.DeleteEventRequest, agenda.v1.Agenda.DeleteEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.DeleteEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.DeleteEventResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("DeleteEvent"))
              .build();
        }
      }
    }
    return getDeleteEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.PutExceptionRequest,
      agenda.v1.Agenda.PutExceptionResponse> getPutExceptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PutException",
      requestType = agenda.v1.Agenda.PutExceptionRequest.class,
      responseType = agenda.v1.Agenda.PutExceptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.PutExceptionRequest,
      agenda.v1.Agenda.PutExceptionResponse> getPutExceptionMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.PutExceptionRequest, agenda.v1.Agenda.PutExceptionResponse> getPutExceptionMethod;
    if ((getPutExceptionMethod = AgendaServiceGrpc.getPutExceptionMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getPutExceptionMethod = AgendaServiceGrpc.getPutExceptionMethod) == null) {
          AgendaServiceGrpc.getPutExceptionMethod = getPutExceptionMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.PutExceptionRequest, agenda.v1.Agenda.PutExceptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PutException"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.PutExceptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.PutExceptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("PutException"))
              .build();
        }
      }
    }
    return getPutExceptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteExceptionRequest,
      agenda.v1.Agenda.DeleteExceptionResponse> getDeleteExceptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteException",
      requestType = agenda.v1.Agenda.DeleteExceptionRequest.class,
      responseType = agenda.v1.Agenda.DeleteExceptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteExceptionRequest,
      agenda.v1.Agenda.DeleteExceptionResponse> getDeleteExceptionMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteExceptionRequest, agenda.v1.Agenda.DeleteExceptionResponse> getDeleteExceptionMethod;
    if ((getDeleteExceptionMethod = AgendaServiceGrpc.getDeleteExceptionMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getDeleteExceptionMethod = AgendaServiceGrpc.getDeleteExceptionMethod) == null) {
          AgendaServiceGrpc.getDeleteExceptionMethod = getDeleteExceptionMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.DeleteExceptionRequest, agenda.v1.Agenda.DeleteExceptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteException"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.DeleteExceptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.DeleteExceptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("DeleteException"))
              .build();
        }
      }
    }
    return getDeleteExceptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.SetMuteRequest,
      agenda.v1.Agenda.SetMuteResponse> getSetMuteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetMute",
      requestType = agenda.v1.Agenda.SetMuteRequest.class,
      responseType = agenda.v1.Agenda.SetMuteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.SetMuteRequest,
      agenda.v1.Agenda.SetMuteResponse> getSetMuteMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.SetMuteRequest, agenda.v1.Agenda.SetMuteResponse> getSetMuteMethod;
    if ((getSetMuteMethod = AgendaServiceGrpc.getSetMuteMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getSetMuteMethod = AgendaServiceGrpc.getSetMuteMethod) == null) {
          AgendaServiceGrpc.getSetMuteMethod = getSetMuteMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.SetMuteRequest, agenda.v1.Agenda.SetMuteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetMute"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.SetMuteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.SetMuteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("SetMute"))
              .build();
        }
      }
    }
    return getSetMuteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.SetMyRemindersRequest,
      agenda.v1.Agenda.SetMyRemindersResponse> getSetMyRemindersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetMyReminders",
      requestType = agenda.v1.Agenda.SetMyRemindersRequest.class,
      responseType = agenda.v1.Agenda.SetMyRemindersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.SetMyRemindersRequest,
      agenda.v1.Agenda.SetMyRemindersResponse> getSetMyRemindersMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.SetMyRemindersRequest, agenda.v1.Agenda.SetMyRemindersResponse> getSetMyRemindersMethod;
    if ((getSetMyRemindersMethod = AgendaServiceGrpc.getSetMyRemindersMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getSetMyRemindersMethod = AgendaServiceGrpc.getSetMyRemindersMethod) == null) {
          AgendaServiceGrpc.getSetMyRemindersMethod = getSetMyRemindersMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.SetMyRemindersRequest, agenda.v1.Agenda.SetMyRemindersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetMyReminders"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.SetMyRemindersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.SetMyRemindersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("SetMyReminders"))
              .build();
        }
      }
    }
    return getSetMyRemindersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.ListCategoriesRequest,
      agenda.v1.Agenda.ListCategoriesResponse> getListCategoriesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListCategories",
      requestType = agenda.v1.Agenda.ListCategoriesRequest.class,
      responseType = agenda.v1.Agenda.ListCategoriesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.ListCategoriesRequest,
      agenda.v1.Agenda.ListCategoriesResponse> getListCategoriesMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.ListCategoriesRequest, agenda.v1.Agenda.ListCategoriesResponse> getListCategoriesMethod;
    if ((getListCategoriesMethod = AgendaServiceGrpc.getListCategoriesMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getListCategoriesMethod = AgendaServiceGrpc.getListCategoriesMethod) == null) {
          AgendaServiceGrpc.getListCategoriesMethod = getListCategoriesMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.ListCategoriesRequest, agenda.v1.Agenda.ListCategoriesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListCategories"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.ListCategoriesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.ListCategoriesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("ListCategories"))
              .build();
        }
      }
    }
    return getListCategoriesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.PutCategoryRequest,
      agenda.v1.Agenda.PutCategoryResponse> getPutCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PutCategory",
      requestType = agenda.v1.Agenda.PutCategoryRequest.class,
      responseType = agenda.v1.Agenda.PutCategoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.PutCategoryRequest,
      agenda.v1.Agenda.PutCategoryResponse> getPutCategoryMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.PutCategoryRequest, agenda.v1.Agenda.PutCategoryResponse> getPutCategoryMethod;
    if ((getPutCategoryMethod = AgendaServiceGrpc.getPutCategoryMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getPutCategoryMethod = AgendaServiceGrpc.getPutCategoryMethod) == null) {
          AgendaServiceGrpc.getPutCategoryMethod = getPutCategoryMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.PutCategoryRequest, agenda.v1.Agenda.PutCategoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PutCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.PutCategoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.PutCategoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("PutCategory"))
              .build();
        }
      }
    }
    return getPutCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteCategoryRequest,
      agenda.v1.Agenda.DeleteCategoryResponse> getDeleteCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteCategory",
      requestType = agenda.v1.Agenda.DeleteCategoryRequest.class,
      responseType = agenda.v1.Agenda.DeleteCategoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteCategoryRequest,
      agenda.v1.Agenda.DeleteCategoryResponse> getDeleteCategoryMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteCategoryRequest, agenda.v1.Agenda.DeleteCategoryResponse> getDeleteCategoryMethod;
    if ((getDeleteCategoryMethod = AgendaServiceGrpc.getDeleteCategoryMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getDeleteCategoryMethod = AgendaServiceGrpc.getDeleteCategoryMethod) == null) {
          AgendaServiceGrpc.getDeleteCategoryMethod = getDeleteCategoryMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.DeleteCategoryRequest, agenda.v1.Agenda.DeleteCategoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.DeleteCategoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.DeleteCategoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("DeleteCategory"))
              .build();
        }
      }
    }
    return getDeleteCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.GetSettingsRequest,
      agenda.v1.Agenda.GetSettingsResponse> getGetSettingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSettings",
      requestType = agenda.v1.Agenda.GetSettingsRequest.class,
      responseType = agenda.v1.Agenda.GetSettingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.GetSettingsRequest,
      agenda.v1.Agenda.GetSettingsResponse> getGetSettingsMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.GetSettingsRequest, agenda.v1.Agenda.GetSettingsResponse> getGetSettingsMethod;
    if ((getGetSettingsMethod = AgendaServiceGrpc.getGetSettingsMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getGetSettingsMethod = AgendaServiceGrpc.getGetSettingsMethod) == null) {
          AgendaServiceGrpc.getGetSettingsMethod = getGetSettingsMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.GetSettingsRequest, agenda.v1.Agenda.GetSettingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSettings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.GetSettingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.GetSettingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("GetSettings"))
              .build();
        }
      }
    }
    return getGetSettingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.PutSettingsRequest,
      agenda.v1.Agenda.PutSettingsResponse> getPutSettingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PutSettings",
      requestType = agenda.v1.Agenda.PutSettingsRequest.class,
      responseType = agenda.v1.Agenda.PutSettingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.PutSettingsRequest,
      agenda.v1.Agenda.PutSettingsResponse> getPutSettingsMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.PutSettingsRequest, agenda.v1.Agenda.PutSettingsResponse> getPutSettingsMethod;
    if ((getPutSettingsMethod = AgendaServiceGrpc.getPutSettingsMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getPutSettingsMethod = AgendaServiceGrpc.getPutSettingsMethod) == null) {
          AgendaServiceGrpc.getPutSettingsMethod = getPutSettingsMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.PutSettingsRequest, agenda.v1.Agenda.PutSettingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PutSettings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.PutSettingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.PutSettingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("PutSettings"))
              .build();
        }
      }
    }
    return getPutSettingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.ExportIcsRequest,
      agenda.v1.Agenda.ExportIcsResponse> getExportIcsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExportIcs",
      requestType = agenda.v1.Agenda.ExportIcsRequest.class,
      responseType = agenda.v1.Agenda.ExportIcsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.ExportIcsRequest,
      agenda.v1.Agenda.ExportIcsResponse> getExportIcsMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.ExportIcsRequest, agenda.v1.Agenda.ExportIcsResponse> getExportIcsMethod;
    if ((getExportIcsMethod = AgendaServiceGrpc.getExportIcsMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getExportIcsMethod = AgendaServiceGrpc.getExportIcsMethod) == null) {
          AgendaServiceGrpc.getExportIcsMethod = getExportIcsMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.ExportIcsRequest, agenda.v1.Agenda.ExportIcsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExportIcs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.ExportIcsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.ExportIcsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("ExportIcs"))
              .build();
        }
      }
    }
    return getExportIcsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.ListRecordsRequest,
      agenda.v1.Agenda.ListRecordsResponse> getListRecordsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRecords",
      requestType = agenda.v1.Agenda.ListRecordsRequest.class,
      responseType = agenda.v1.Agenda.ListRecordsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.ListRecordsRequest,
      agenda.v1.Agenda.ListRecordsResponse> getListRecordsMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.ListRecordsRequest, agenda.v1.Agenda.ListRecordsResponse> getListRecordsMethod;
    if ((getListRecordsMethod = AgendaServiceGrpc.getListRecordsMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getListRecordsMethod = AgendaServiceGrpc.getListRecordsMethod) == null) {
          AgendaServiceGrpc.getListRecordsMethod = getListRecordsMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.ListRecordsRequest, agenda.v1.Agenda.ListRecordsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRecords"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.ListRecordsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.ListRecordsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("ListRecords"))
              .build();
        }
      }
    }
    return getListRecordsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.GetRecordRequest,
      agenda.v1.Agenda.GetRecordResponse> getGetRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRecord",
      requestType = agenda.v1.Agenda.GetRecordRequest.class,
      responseType = agenda.v1.Agenda.GetRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.GetRecordRequest,
      agenda.v1.Agenda.GetRecordResponse> getGetRecordMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.GetRecordRequest, agenda.v1.Agenda.GetRecordResponse> getGetRecordMethod;
    if ((getGetRecordMethod = AgendaServiceGrpc.getGetRecordMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getGetRecordMethod = AgendaServiceGrpc.getGetRecordMethod) == null) {
          AgendaServiceGrpc.getGetRecordMethod = getGetRecordMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.GetRecordRequest, agenda.v1.Agenda.GetRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.GetRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.GetRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("GetRecord"))
              .build();
        }
      }
    }
    return getGetRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.PutRecordRequest,
      agenda.v1.Agenda.PutRecordResponse> getPutRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PutRecord",
      requestType = agenda.v1.Agenda.PutRecordRequest.class,
      responseType = agenda.v1.Agenda.PutRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.PutRecordRequest,
      agenda.v1.Agenda.PutRecordResponse> getPutRecordMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.PutRecordRequest, agenda.v1.Agenda.PutRecordResponse> getPutRecordMethod;
    if ((getPutRecordMethod = AgendaServiceGrpc.getPutRecordMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getPutRecordMethod = AgendaServiceGrpc.getPutRecordMethod) == null) {
          AgendaServiceGrpc.getPutRecordMethod = getPutRecordMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.PutRecordRequest, agenda.v1.Agenda.PutRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PutRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.PutRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.PutRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("PutRecord"))
              .build();
        }
      }
    }
    return getPutRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteRecordRequest,
      agenda.v1.Agenda.DeleteRecordResponse> getDeleteRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteRecord",
      requestType = agenda.v1.Agenda.DeleteRecordRequest.class,
      responseType = agenda.v1.Agenda.DeleteRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteRecordRequest,
      agenda.v1.Agenda.DeleteRecordResponse> getDeleteRecordMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteRecordRequest, agenda.v1.Agenda.DeleteRecordResponse> getDeleteRecordMethod;
    if ((getDeleteRecordMethod = AgendaServiceGrpc.getDeleteRecordMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getDeleteRecordMethod = AgendaServiceGrpc.getDeleteRecordMethod) == null) {
          AgendaServiceGrpc.getDeleteRecordMethod = getDeleteRecordMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.DeleteRecordRequest, agenda.v1.Agenda.DeleteRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.DeleteRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.DeleteRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("DeleteRecord"))
              .build();
        }
      }
    }
    return getDeleteRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.AddLogRequest,
      agenda.v1.Agenda.AddLogResponse> getAddLogMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddLog",
      requestType = agenda.v1.Agenda.AddLogRequest.class,
      responseType = agenda.v1.Agenda.AddLogResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.AddLogRequest,
      agenda.v1.Agenda.AddLogResponse> getAddLogMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.AddLogRequest, agenda.v1.Agenda.AddLogResponse> getAddLogMethod;
    if ((getAddLogMethod = AgendaServiceGrpc.getAddLogMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getAddLogMethod = AgendaServiceGrpc.getAddLogMethod) == null) {
          AgendaServiceGrpc.getAddLogMethod = getAddLogMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.AddLogRequest, agenda.v1.Agenda.AddLogResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddLog"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.AddLogRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.AddLogResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("AddLog"))
              .build();
        }
      }
    }
    return getAddLogMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteLogRequest,
      agenda.v1.Agenda.DeleteLogResponse> getDeleteLogMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteLog",
      requestType = agenda.v1.Agenda.DeleteLogRequest.class,
      responseType = agenda.v1.Agenda.DeleteLogResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteLogRequest,
      agenda.v1.Agenda.DeleteLogResponse> getDeleteLogMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteLogRequest, agenda.v1.Agenda.DeleteLogResponse> getDeleteLogMethod;
    if ((getDeleteLogMethod = AgendaServiceGrpc.getDeleteLogMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getDeleteLogMethod = AgendaServiceGrpc.getDeleteLogMethod) == null) {
          AgendaServiceGrpc.getDeleteLogMethod = getDeleteLogMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.DeleteLogRequest, agenda.v1.Agenda.DeleteLogResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteLog"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.DeleteLogRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.DeleteLogResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("DeleteLog"))
              .build();
        }
      }
    }
    return getDeleteLogMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.MarkDoneRequest,
      agenda.v1.Agenda.MarkDoneResponse> getMarkDoneMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MarkDone",
      requestType = agenda.v1.Agenda.MarkDoneRequest.class,
      responseType = agenda.v1.Agenda.MarkDoneResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.MarkDoneRequest,
      agenda.v1.Agenda.MarkDoneResponse> getMarkDoneMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.MarkDoneRequest, agenda.v1.Agenda.MarkDoneResponse> getMarkDoneMethod;
    if ((getMarkDoneMethod = AgendaServiceGrpc.getMarkDoneMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getMarkDoneMethod = AgendaServiceGrpc.getMarkDoneMethod) == null) {
          AgendaServiceGrpc.getMarkDoneMethod = getMarkDoneMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.MarkDoneRequest, agenda.v1.Agenda.MarkDoneResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MarkDone"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.MarkDoneRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.MarkDoneResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("MarkDone"))
              .build();
        }
      }
    }
    return getMarkDoneMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.CreateUploadRequest,
      agenda.v1.Agenda.CreateUploadResponse> getCreateUploadMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpload",
      requestType = agenda.v1.Agenda.CreateUploadRequest.class,
      responseType = agenda.v1.Agenda.CreateUploadResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.CreateUploadRequest,
      agenda.v1.Agenda.CreateUploadResponse> getCreateUploadMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.CreateUploadRequest, agenda.v1.Agenda.CreateUploadResponse> getCreateUploadMethod;
    if ((getCreateUploadMethod = AgendaServiceGrpc.getCreateUploadMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getCreateUploadMethod = AgendaServiceGrpc.getCreateUploadMethod) == null) {
          AgendaServiceGrpc.getCreateUploadMethod = getCreateUploadMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.CreateUploadRequest, agenda.v1.Agenda.CreateUploadResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpload"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.CreateUploadRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.CreateUploadResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("CreateUpload"))
              .build();
        }
      }
    }
    return getCreateUploadMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.ConfirmUploadRequest,
      agenda.v1.Agenda.ConfirmUploadResponse> getConfirmUploadMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ConfirmUpload",
      requestType = agenda.v1.Agenda.ConfirmUploadRequest.class,
      responseType = agenda.v1.Agenda.ConfirmUploadResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.ConfirmUploadRequest,
      agenda.v1.Agenda.ConfirmUploadResponse> getConfirmUploadMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.ConfirmUploadRequest, agenda.v1.Agenda.ConfirmUploadResponse> getConfirmUploadMethod;
    if ((getConfirmUploadMethod = AgendaServiceGrpc.getConfirmUploadMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getConfirmUploadMethod = AgendaServiceGrpc.getConfirmUploadMethod) == null) {
          AgendaServiceGrpc.getConfirmUploadMethod = getConfirmUploadMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.ConfirmUploadRequest, agenda.v1.Agenda.ConfirmUploadResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ConfirmUpload"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.ConfirmUploadRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.ConfirmUploadResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("ConfirmUpload"))
              .build();
        }
      }
    }
    return getConfirmUploadMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteFileRequest,
      agenda.v1.Agenda.DeleteFileResponse> getDeleteFileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteFile",
      requestType = agenda.v1.Agenda.DeleteFileRequest.class,
      responseType = agenda.v1.Agenda.DeleteFileResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteFileRequest,
      agenda.v1.Agenda.DeleteFileResponse> getDeleteFileMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.DeleteFileRequest, agenda.v1.Agenda.DeleteFileResponse> getDeleteFileMethod;
    if ((getDeleteFileMethod = AgendaServiceGrpc.getDeleteFileMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getDeleteFileMethod = AgendaServiceGrpc.getDeleteFileMethod) == null) {
          AgendaServiceGrpc.getDeleteFileMethod = getDeleteFileMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.DeleteFileRequest, agenda.v1.Agenda.DeleteFileResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteFile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.DeleteFileRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.DeleteFileResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("DeleteFile"))
              .build();
        }
      }
    }
    return getDeleteFileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<agenda.v1.Agenda.GetFileUrlRequest,
      agenda.v1.Agenda.GetFileUrlResponse> getGetFileUrlMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetFileUrl",
      requestType = agenda.v1.Agenda.GetFileUrlRequest.class,
      responseType = agenda.v1.Agenda.GetFileUrlResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<agenda.v1.Agenda.GetFileUrlRequest,
      agenda.v1.Agenda.GetFileUrlResponse> getGetFileUrlMethod() {
    io.grpc.MethodDescriptor<agenda.v1.Agenda.GetFileUrlRequest, agenda.v1.Agenda.GetFileUrlResponse> getGetFileUrlMethod;
    if ((getGetFileUrlMethod = AgendaServiceGrpc.getGetFileUrlMethod) == null) {
      synchronized (AgendaServiceGrpc.class) {
        if ((getGetFileUrlMethod = AgendaServiceGrpc.getGetFileUrlMethod) == null) {
          AgendaServiceGrpc.getGetFileUrlMethod = getGetFileUrlMethod =
              io.grpc.MethodDescriptor.<agenda.v1.Agenda.GetFileUrlRequest, agenda.v1.Agenda.GetFileUrlResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetFileUrl"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.GetFileUrlRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  agenda.v1.Agenda.GetFileUrlResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgendaServiceMethodDescriptorSupplier("GetFileUrl"))
              .build();
        }
      }
    }
    return getGetFileUrlMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AgendaServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AgendaServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AgendaServiceStub>() {
        @java.lang.Override
        public AgendaServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AgendaServiceStub(channel, callOptions);
        }
      };
    return AgendaServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AgendaServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AgendaServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AgendaServiceBlockingStub>() {
        @java.lang.Override
        public AgendaServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AgendaServiceBlockingStub(channel, callOptions);
        }
      };
    return AgendaServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AgendaServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AgendaServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AgendaServiceFutureStub>() {
        @java.lang.Override
        public AgendaServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AgendaServiceFutureStub(channel, callOptions);
        }
      };
    return AgendaServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * AgendaService keeps the dates a person or a family wants to remember: birthdays, events, appointments, lessons,
   * reminders, with recurrence (also on the Vietnamese lunar calendar) and reminders that arrive as notifications.
   * Events belong to a workspace (the personal one or a family); every request names a workspace_id and the service
   * checks the membership with the workspace service (a stranger gets NOT_FOUND). Dates are "YYYY-MM-DD" and times
   * "HH:MM", local to the time zone of the event; an all day event has no time.
   * Safety contract of the writes: CreateEvent carries the id (a UUID made by the client) and is idempotent on it; every
   * update carries a required expected_version (ABORTED when stale); delete and the mute are idempotent by state.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * ListEvents lists the events of a workspace that have an occurrence between from and to (dates, inclusive), with the
     * exceptions of their recurring series in that window. An event of the caller's reminder list carries muted and
     * my_reminders. query filters by text in the title, notes or place. Permission: agenda:event:read.
     * </pre>
     */
    default void listEvents(agenda.v1.Agenda.ListEventsRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.ListEventsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetEvent returns one event. Permission: agenda:event:read.
     * </pre>
     */
    default void getEvent(agenda.v1.Agenda.GetEventRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.GetEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetEventMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListUpcoming expands the next occurrences of the events of a workspace from today, at most limit, with the
     * moved and cancelled ones applied. Permission: agenda:event:read.
     * </pre>
     */
    default void listUpcoming(agenda.v1.Agenda.ListUpcomingRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.ListUpcomingResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListUpcomingMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateEvent adds an event; a second call with the same id returns the stored event. Permission: agenda:event:write.
     * </pre>
     */
    default void createEvent(agenda.v1.Agenda.CreateEventRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.CreateEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateEventMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateEvent changes an event: all of it, or (for a recurring one) the occurrence_date and the ones after it, which
     * splits the series. Permission: agenda:event:write.
     * </pre>
     */
    default void updateEvent(agenda.v1.Agenda.UpdateEventRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.UpdateEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateEventMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteEvent deletes an event, or a recurring one from occurrence_date on. Permission: agenda:event:write.
     * </pre>
     */
    default void deleteEvent(agenda.v1.Agenda.DeleteEventRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteEventMethod(), responseObserver);
    }

    /**
     * <pre>
     * PutException cancels or moves one occurrence of a recurring event, or turns its reminders off. Permission: agenda:event:write.
     * </pre>
     */
    default void putException(agenda.v1.Agenda.PutExceptionRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.PutExceptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPutExceptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteException puts an occurrence back as the series says. Permission: agenda:event:write.
     * </pre>
     */
    default void deleteException(agenda.v1.Agenda.DeleteExceptionRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteExceptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteExceptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetMute mutes an event for the caller only (no reminder reaches this user; the others are not touched). Permission: agenda:event:write.
     * </pre>
     */
    default void setMute(agenda.v1.Agenda.SetMuteRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.SetMuteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetMuteMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetMyReminders replaces the personal extra reminders of the caller on an event (up to 5, the others do not see them). Permission: agenda:event:write.
     * </pre>
     */
    default void setMyReminders(agenda.v1.Agenda.SetMyRemindersRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.SetMyRemindersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetMyRemindersMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListCategories lists the categories of a workspace. Permission: agenda:event:read.
     * </pre>
     */
    default void listCategories(agenda.v1.Agenda.ListCategoriesRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.ListCategoriesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListCategoriesMethod(), responseObserver);
    }

    /**
     * <pre>
     * PutCategory adds a category (empty id) or changes one. Permission: agenda:event:write.
     * </pre>
     */
    default void putCategory(agenda.v1.Agenda.PutCategoryRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.PutCategoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPutCategoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteCategory deletes a category; its events keep their color and lose the category. Permission: agenda:event:write.
     * </pre>
     */
    default void deleteCategory(agenda.v1.Agenda.DeleteCategoryRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteCategoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteCategoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetSettings returns the own settings (the morning time, the week start, the default reminders of each kind). Permission: agenda:event:read.
     * </pre>
     */
    default void getSettings(agenda.v1.Agenda.GetSettingsRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.GetSettingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSettingsMethod(), responseObserver);
    }

    /**
     * <pre>
     * PutSettings replaces the own settings. Permission: agenda:event:write.
     * </pre>
     */
    default void putSettings(agenda.v1.Agenda.PutSettingsRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.PutSettingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPutSettingsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ExportIcs returns the events of a workspace as an iCalendar file; the lunar ones are written as the solar dates
     * they fall on in the next years (RFC 5545 has no Vietnamese lunar rule). Permission: agenda:event:read.
     * </pre>
     */
    default void exportIcs(agenda.v1.Agenda.ExportIcsRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.ExportIcsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExportIcsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListRecords lists the records of a workspace (optionally of one kind) the caller may see: not the private ones of others. The document number is masked. Permission: agenda:event:read.
     * </pre>
     */
    default void listRecords(agenda.v1.Agenda.ListRecordsRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.ListRecordsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRecordsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetRecord returns one record with its history and files (the document number in full). Permission: agenda:event:read.
     * </pre>
     */
    default void getRecord(agenda.v1.Agenda.GetRecordRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.GetRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * PutRecord creates (expected_version 0, idempotent on id) or changes a record and rebuilds its linked event, so the dates reach the calendar and the reminders. Permission: agenda:event:write.
     * </pre>
     */
    default void putRecord(agenda.v1.Agenda.PutRecordRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.PutRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPutRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteRecord deletes a record, its linked event, history and files. Permission: agenda:event:write.
     * </pre>
     */
    default void deleteRecord(agenda.v1.Agenda.DeleteRecordRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * AddLog adds an entry (a repair, a maintenance done, a renewal) to the history of a record. Permission: agenda:event:write.
     * </pre>
     */
    default void addLog(agenda.v1.Agenda.AddLogRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.AddLogResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddLogMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteLog removes an entry of the history. Permission: agenda:event:write.
     * </pre>
     */
    default void deleteLog(agenda.v1.Agenda.DeleteLogRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteLogResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteLogMethod(), responseObserver);
    }

    /**
     * <pre>
     * MarkDone records that a home maintenance was done on on_date (next due date: new_date or on_date plus the interval), or renews an expiry record (new_date is the new expiry date). Permission: agenda:event:write.
     * </pre>
     */
    default void markDone(agenda.v1.Agenda.MarkDoneRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.MarkDoneResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMarkDoneMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateUpload checks the limits (images and PDF, 10 MB, 10 files per record), stores an unconfirmed file row and returns a short lived URL the browser uploads the bytes to. Permission: agenda:event:write.
     * </pre>
     */
    default void createUpload(agenda.v1.Agenda.CreateUploadRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.CreateUploadResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUploadMethod(), responseObserver);
    }

    /**
     * <pre>
     * ConfirmUpload checks the object is in storage and makes the file part of the record. Permission: agenda:event:write.
     * </pre>
     */
    default void confirmUpload(agenda.v1.Agenda.ConfirmUploadRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.ConfirmUploadResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getConfirmUploadMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteFile removes a file of a record (and its object). Permission: agenda:event:write.
     * </pre>
     */
    default void deleteFile(agenda.v1.Agenda.DeleteFileRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteFileResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteFileMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetFileUrl returns a short lived URL to download a file. Permission: agenda:event:read.
     * </pre>
     */
    default void getFileUrl(agenda.v1.Agenda.GetFileUrlRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.GetFileUrlResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetFileUrlMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service AgendaService.
   * <pre>
   * AgendaService keeps the dates a person or a family wants to remember: birthdays, events, appointments, lessons,
   * reminders, with recurrence (also on the Vietnamese lunar calendar) and reminders that arrive as notifications.
   * Events belong to a workspace (the personal one or a family); every request names a workspace_id and the service
   * checks the membership with the workspace service (a stranger gets NOT_FOUND). Dates are "YYYY-MM-DD" and times
   * "HH:MM", local to the time zone of the event; an all day event has no time.
   * Safety contract of the writes: CreateEvent carries the id (a UUID made by the client) and is idempotent on it; every
   * update carries a required expected_version (ABORTED when stale); delete and the mute are idempotent by state.
   * </pre>
   */
  public static abstract class AgendaServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return AgendaServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service AgendaService.
   * <pre>
   * AgendaService keeps the dates a person or a family wants to remember: birthdays, events, appointments, lessons,
   * reminders, with recurrence (also on the Vietnamese lunar calendar) and reminders that arrive as notifications.
   * Events belong to a workspace (the personal one or a family); every request names a workspace_id and the service
   * checks the membership with the workspace service (a stranger gets NOT_FOUND). Dates are "YYYY-MM-DD" and times
   * "HH:MM", local to the time zone of the event; an all day event has no time.
   * Safety contract of the writes: CreateEvent carries the id (a UUID made by the client) and is idempotent on it; every
   * update carries a required expected_version (ABORTED when stale); delete and the mute are idempotent by state.
   * </pre>
   */
  public static final class AgendaServiceStub
      extends io.grpc.stub.AbstractAsyncStub<AgendaServiceStub> {
    private AgendaServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AgendaServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AgendaServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListEvents lists the events of a workspace that have an occurrence between from and to (dates, inclusive), with the
     * exceptions of their recurring series in that window. An event of the caller's reminder list carries muted and
     * my_reminders. query filters by text in the title, notes or place. Permission: agenda:event:read.
     * </pre>
     */
    public void listEvents(agenda.v1.Agenda.ListEventsRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.ListEventsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetEvent returns one event. Permission: agenda:event:read.
     * </pre>
     */
    public void getEvent(agenda.v1.Agenda.GetEventRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.GetEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListUpcoming expands the next occurrences of the events of a workspace from today, at most limit, with the
     * moved and cancelled ones applied. Permission: agenda:event:read.
     * </pre>
     */
    public void listUpcoming(agenda.v1.Agenda.ListUpcomingRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.ListUpcomingResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListUpcomingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateEvent adds an event; a second call with the same id returns the stored event. Permission: agenda:event:write.
     * </pre>
     */
    public void createEvent(agenda.v1.Agenda.CreateEventRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.CreateEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateEvent changes an event: all of it, or (for a recurring one) the occurrence_date and the ones after it, which
     * splits the series. Permission: agenda:event:write.
     * </pre>
     */
    public void updateEvent(agenda.v1.Agenda.UpdateEventRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.UpdateEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteEvent deletes an event, or a recurring one from occurrence_date on. Permission: agenda:event:write.
     * </pre>
     */
    public void deleteEvent(agenda.v1.Agenda.DeleteEventRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PutException cancels or moves one occurrence of a recurring event, or turns its reminders off. Permission: agenda:event:write.
     * </pre>
     */
    public void putException(agenda.v1.Agenda.PutExceptionRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.PutExceptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPutExceptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteException puts an occurrence back as the series says. Permission: agenda:event:write.
     * </pre>
     */
    public void deleteException(agenda.v1.Agenda.DeleteExceptionRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteExceptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteExceptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetMute mutes an event for the caller only (no reminder reaches this user; the others are not touched). Permission: agenda:event:write.
     * </pre>
     */
    public void setMute(agenda.v1.Agenda.SetMuteRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.SetMuteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetMuteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetMyReminders replaces the personal extra reminders of the caller on an event (up to 5, the others do not see them). Permission: agenda:event:write.
     * </pre>
     */
    public void setMyReminders(agenda.v1.Agenda.SetMyRemindersRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.SetMyRemindersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetMyRemindersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListCategories lists the categories of a workspace. Permission: agenda:event:read.
     * </pre>
     */
    public void listCategories(agenda.v1.Agenda.ListCategoriesRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.ListCategoriesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListCategoriesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PutCategory adds a category (empty id) or changes one. Permission: agenda:event:write.
     * </pre>
     */
    public void putCategory(agenda.v1.Agenda.PutCategoryRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.PutCategoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPutCategoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteCategory deletes a category; its events keep their color and lose the category. Permission: agenda:event:write.
     * </pre>
     */
    public void deleteCategory(agenda.v1.Agenda.DeleteCategoryRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteCategoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteCategoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetSettings returns the own settings (the morning time, the week start, the default reminders of each kind). Permission: agenda:event:read.
     * </pre>
     */
    public void getSettings(agenda.v1.Agenda.GetSettingsRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.GetSettingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSettingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PutSettings replaces the own settings. Permission: agenda:event:write.
     * </pre>
     */
    public void putSettings(agenda.v1.Agenda.PutSettingsRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.PutSettingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPutSettingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ExportIcs returns the events of a workspace as an iCalendar file; the lunar ones are written as the solar dates
     * they fall on in the next years (RFC 5545 has no Vietnamese lunar rule). Permission: agenda:event:read.
     * </pre>
     */
    public void exportIcs(agenda.v1.Agenda.ExportIcsRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.ExportIcsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExportIcsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListRecords lists the records of a workspace (optionally of one kind) the caller may see: not the private ones of others. The document number is masked. Permission: agenda:event:read.
     * </pre>
     */
    public void listRecords(agenda.v1.Agenda.ListRecordsRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.ListRecordsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRecordsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetRecord returns one record with its history and files (the document number in full). Permission: agenda:event:read.
     * </pre>
     */
    public void getRecord(agenda.v1.Agenda.GetRecordRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.GetRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PutRecord creates (expected_version 0, idempotent on id) or changes a record and rebuilds its linked event, so the dates reach the calendar and the reminders. Permission: agenda:event:write.
     * </pre>
     */
    public void putRecord(agenda.v1.Agenda.PutRecordRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.PutRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPutRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteRecord deletes a record, its linked event, history and files. Permission: agenda:event:write.
     * </pre>
     */
    public void deleteRecord(agenda.v1.Agenda.DeleteRecordRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AddLog adds an entry (a repair, a maintenance done, a renewal) to the history of a record. Permission: agenda:event:write.
     * </pre>
     */
    public void addLog(agenda.v1.Agenda.AddLogRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.AddLogResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddLogMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteLog removes an entry of the history. Permission: agenda:event:write.
     * </pre>
     */
    public void deleteLog(agenda.v1.Agenda.DeleteLogRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteLogResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteLogMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * MarkDone records that a home maintenance was done on on_date (next due date: new_date or on_date plus the interval), or renews an expiry record (new_date is the new expiry date). Permission: agenda:event:write.
     * </pre>
     */
    public void markDone(agenda.v1.Agenda.MarkDoneRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.MarkDoneResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMarkDoneMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateUpload checks the limits (images and PDF, 10 MB, 10 files per record), stores an unconfirmed file row and returns a short lived URL the browser uploads the bytes to. Permission: agenda:event:write.
     * </pre>
     */
    public void createUpload(agenda.v1.Agenda.CreateUploadRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.CreateUploadResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUploadMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ConfirmUpload checks the object is in storage and makes the file part of the record. Permission: agenda:event:write.
     * </pre>
     */
    public void confirmUpload(agenda.v1.Agenda.ConfirmUploadRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.ConfirmUploadResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getConfirmUploadMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteFile removes a file of a record (and its object). Permission: agenda:event:write.
     * </pre>
     */
    public void deleteFile(agenda.v1.Agenda.DeleteFileRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteFileResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteFileMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetFileUrl returns a short lived URL to download a file. Permission: agenda:event:read.
     * </pre>
     */
    public void getFileUrl(agenda.v1.Agenda.GetFileUrlRequest request,
        io.grpc.stub.StreamObserver<agenda.v1.Agenda.GetFileUrlResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetFileUrlMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service AgendaService.
   * <pre>
   * AgendaService keeps the dates a person or a family wants to remember: birthdays, events, appointments, lessons,
   * reminders, with recurrence (also on the Vietnamese lunar calendar) and reminders that arrive as notifications.
   * Events belong to a workspace (the personal one or a family); every request names a workspace_id and the service
   * checks the membership with the workspace service (a stranger gets NOT_FOUND). Dates are "YYYY-MM-DD" and times
   * "HH:MM", local to the time zone of the event; an all day event has no time.
   * Safety contract of the writes: CreateEvent carries the id (a UUID made by the client) and is idempotent on it; every
   * update carries a required expected_version (ABORTED when stale); delete and the mute are idempotent by state.
   * </pre>
   */
  public static final class AgendaServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<AgendaServiceBlockingStub> {
    private AgendaServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AgendaServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AgendaServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListEvents lists the events of a workspace that have an occurrence between from and to (dates, inclusive), with the
     * exceptions of their recurring series in that window. An event of the caller's reminder list carries muted and
     * my_reminders. query filters by text in the title, notes or place. Permission: agenda:event:read.
     * </pre>
     */
    public agenda.v1.Agenda.ListEventsResponse listEvents(agenda.v1.Agenda.ListEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetEvent returns one event. Permission: agenda:event:read.
     * </pre>
     */
    public agenda.v1.Agenda.GetEventResponse getEvent(agenda.v1.Agenda.GetEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetEventMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListUpcoming expands the next occurrences of the events of a workspace from today, at most limit, with the
     * moved and cancelled ones applied. Permission: agenda:event:read.
     * </pre>
     */
    public agenda.v1.Agenda.ListUpcomingResponse listUpcoming(agenda.v1.Agenda.ListUpcomingRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListUpcomingMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateEvent adds an event; a second call with the same id returns the stored event. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.CreateEventResponse createEvent(agenda.v1.Agenda.CreateEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateEventMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateEvent changes an event: all of it, or (for a recurring one) the occurrence_date and the ones after it, which
     * splits the series. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.UpdateEventResponse updateEvent(agenda.v1.Agenda.UpdateEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateEventMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteEvent deletes an event, or a recurring one from occurrence_date on. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.DeleteEventResponse deleteEvent(agenda.v1.Agenda.DeleteEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteEventMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PutException cancels or moves one occurrence of a recurring event, or turns its reminders off. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.PutExceptionResponse putException(agenda.v1.Agenda.PutExceptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPutExceptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteException puts an occurrence back as the series says. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.DeleteExceptionResponse deleteException(agenda.v1.Agenda.DeleteExceptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteExceptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetMute mutes an event for the caller only (no reminder reaches this user; the others are not touched). Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.SetMuteResponse setMute(agenda.v1.Agenda.SetMuteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetMuteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetMyReminders replaces the personal extra reminders of the caller on an event (up to 5, the others do not see them). Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.SetMyRemindersResponse setMyReminders(agenda.v1.Agenda.SetMyRemindersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetMyRemindersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListCategories lists the categories of a workspace. Permission: agenda:event:read.
     * </pre>
     */
    public agenda.v1.Agenda.ListCategoriesResponse listCategories(agenda.v1.Agenda.ListCategoriesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListCategoriesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PutCategory adds a category (empty id) or changes one. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.PutCategoryResponse putCategory(agenda.v1.Agenda.PutCategoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPutCategoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteCategory deletes a category; its events keep their color and lose the category. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.DeleteCategoryResponse deleteCategory(agenda.v1.Agenda.DeleteCategoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteCategoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetSettings returns the own settings (the morning time, the week start, the default reminders of each kind). Permission: agenda:event:read.
     * </pre>
     */
    public agenda.v1.Agenda.GetSettingsResponse getSettings(agenda.v1.Agenda.GetSettingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSettingsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PutSettings replaces the own settings. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.PutSettingsResponse putSettings(agenda.v1.Agenda.PutSettingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPutSettingsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ExportIcs returns the events of a workspace as an iCalendar file; the lunar ones are written as the solar dates
     * they fall on in the next years (RFC 5545 has no Vietnamese lunar rule). Permission: agenda:event:read.
     * </pre>
     */
    public agenda.v1.Agenda.ExportIcsResponse exportIcs(agenda.v1.Agenda.ExportIcsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExportIcsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListRecords lists the records of a workspace (optionally of one kind) the caller may see: not the private ones of others. The document number is masked. Permission: agenda:event:read.
     * </pre>
     */
    public agenda.v1.Agenda.ListRecordsResponse listRecords(agenda.v1.Agenda.ListRecordsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRecordsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetRecord returns one record with its history and files (the document number in full). Permission: agenda:event:read.
     * </pre>
     */
    public agenda.v1.Agenda.GetRecordResponse getRecord(agenda.v1.Agenda.GetRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PutRecord creates (expected_version 0, idempotent on id) or changes a record and rebuilds its linked event, so the dates reach the calendar and the reminders. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.PutRecordResponse putRecord(agenda.v1.Agenda.PutRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPutRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteRecord deletes a record, its linked event, history and files. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.DeleteRecordResponse deleteRecord(agenda.v1.Agenda.DeleteRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AddLog adds an entry (a repair, a maintenance done, a renewal) to the history of a record. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.AddLogResponse addLog(agenda.v1.Agenda.AddLogRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddLogMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteLog removes an entry of the history. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.DeleteLogResponse deleteLog(agenda.v1.Agenda.DeleteLogRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteLogMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * MarkDone records that a home maintenance was done on on_date (next due date: new_date or on_date plus the interval), or renews an expiry record (new_date is the new expiry date). Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.MarkDoneResponse markDone(agenda.v1.Agenda.MarkDoneRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMarkDoneMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateUpload checks the limits (images and PDF, 10 MB, 10 files per record), stores an unconfirmed file row and returns a short lived URL the browser uploads the bytes to. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.CreateUploadResponse createUpload(agenda.v1.Agenda.CreateUploadRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUploadMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ConfirmUpload checks the object is in storage and makes the file part of the record. Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.ConfirmUploadResponse confirmUpload(agenda.v1.Agenda.ConfirmUploadRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getConfirmUploadMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteFile removes a file of a record (and its object). Permission: agenda:event:write.
     * </pre>
     */
    public agenda.v1.Agenda.DeleteFileResponse deleteFile(agenda.v1.Agenda.DeleteFileRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteFileMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetFileUrl returns a short lived URL to download a file. Permission: agenda:event:read.
     * </pre>
     */
    public agenda.v1.Agenda.GetFileUrlResponse getFileUrl(agenda.v1.Agenda.GetFileUrlRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetFileUrlMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service AgendaService.
   * <pre>
   * AgendaService keeps the dates a person or a family wants to remember: birthdays, events, appointments, lessons,
   * reminders, with recurrence (also on the Vietnamese lunar calendar) and reminders that arrive as notifications.
   * Events belong to a workspace (the personal one or a family); every request names a workspace_id and the service
   * checks the membership with the workspace service (a stranger gets NOT_FOUND). Dates are "YYYY-MM-DD" and times
   * "HH:MM", local to the time zone of the event; an all day event has no time.
   * Safety contract of the writes: CreateEvent carries the id (a UUID made by the client) and is idempotent on it; every
   * update carries a required expected_version (ABORTED when stale); delete and the mute are idempotent by state.
   * </pre>
   */
  public static final class AgendaServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<AgendaServiceFutureStub> {
    private AgendaServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AgendaServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AgendaServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListEvents lists the events of a workspace that have an occurrence between from and to (dates, inclusive), with the
     * exceptions of their recurring series in that window. An event of the caller's reminder list carries muted and
     * my_reminders. query filters by text in the title, notes or place. Permission: agenda:event:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.ListEventsResponse> listEvents(
        agenda.v1.Agenda.ListEventsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListEventsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetEvent returns one event. Permission: agenda:event:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.GetEventResponse> getEvent(
        agenda.v1.Agenda.GetEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetEventMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListUpcoming expands the next occurrences of the events of a workspace from today, at most limit, with the
     * moved and cancelled ones applied. Permission: agenda:event:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.ListUpcomingResponse> listUpcoming(
        agenda.v1.Agenda.ListUpcomingRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListUpcomingMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateEvent adds an event; a second call with the same id returns the stored event. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.CreateEventResponse> createEvent(
        agenda.v1.Agenda.CreateEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateEventMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateEvent changes an event: all of it, or (for a recurring one) the occurrence_date and the ones after it, which
     * splits the series. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.UpdateEventResponse> updateEvent(
        agenda.v1.Agenda.UpdateEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateEventMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteEvent deletes an event, or a recurring one from occurrence_date on. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.DeleteEventResponse> deleteEvent(
        agenda.v1.Agenda.DeleteEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteEventMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PutException cancels or moves one occurrence of a recurring event, or turns its reminders off. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.PutExceptionResponse> putException(
        agenda.v1.Agenda.PutExceptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPutExceptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteException puts an occurrence back as the series says. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.DeleteExceptionResponse> deleteException(
        agenda.v1.Agenda.DeleteExceptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteExceptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetMute mutes an event for the caller only (no reminder reaches this user; the others are not touched). Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.SetMuteResponse> setMute(
        agenda.v1.Agenda.SetMuteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetMuteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetMyReminders replaces the personal extra reminders of the caller on an event (up to 5, the others do not see them). Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.SetMyRemindersResponse> setMyReminders(
        agenda.v1.Agenda.SetMyRemindersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetMyRemindersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListCategories lists the categories of a workspace. Permission: agenda:event:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.ListCategoriesResponse> listCategories(
        agenda.v1.Agenda.ListCategoriesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListCategoriesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PutCategory adds a category (empty id) or changes one. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.PutCategoryResponse> putCategory(
        agenda.v1.Agenda.PutCategoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPutCategoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteCategory deletes a category; its events keep their color and lose the category. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.DeleteCategoryResponse> deleteCategory(
        agenda.v1.Agenda.DeleteCategoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteCategoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetSettings returns the own settings (the morning time, the week start, the default reminders of each kind). Permission: agenda:event:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.GetSettingsResponse> getSettings(
        agenda.v1.Agenda.GetSettingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSettingsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PutSettings replaces the own settings. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.PutSettingsResponse> putSettings(
        agenda.v1.Agenda.PutSettingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPutSettingsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ExportIcs returns the events of a workspace as an iCalendar file; the lunar ones are written as the solar dates
     * they fall on in the next years (RFC 5545 has no Vietnamese lunar rule). Permission: agenda:event:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.ExportIcsResponse> exportIcs(
        agenda.v1.Agenda.ExportIcsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExportIcsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListRecords lists the records of a workspace (optionally of one kind) the caller may see: not the private ones of others. The document number is masked. Permission: agenda:event:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.ListRecordsResponse> listRecords(
        agenda.v1.Agenda.ListRecordsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRecordsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetRecord returns one record with its history and files (the document number in full). Permission: agenda:event:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.GetRecordResponse> getRecord(
        agenda.v1.Agenda.GetRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PutRecord creates (expected_version 0, idempotent on id) or changes a record and rebuilds its linked event, so the dates reach the calendar and the reminders. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.PutRecordResponse> putRecord(
        agenda.v1.Agenda.PutRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPutRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteRecord deletes a record, its linked event, history and files. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.DeleteRecordResponse> deleteRecord(
        agenda.v1.Agenda.DeleteRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AddLog adds an entry (a repair, a maintenance done, a renewal) to the history of a record. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.AddLogResponse> addLog(
        agenda.v1.Agenda.AddLogRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddLogMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteLog removes an entry of the history. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.DeleteLogResponse> deleteLog(
        agenda.v1.Agenda.DeleteLogRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteLogMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * MarkDone records that a home maintenance was done on on_date (next due date: new_date or on_date plus the interval), or renews an expiry record (new_date is the new expiry date). Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.MarkDoneResponse> markDone(
        agenda.v1.Agenda.MarkDoneRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMarkDoneMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateUpload checks the limits (images and PDF, 10 MB, 10 files per record), stores an unconfirmed file row and returns a short lived URL the browser uploads the bytes to. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.CreateUploadResponse> createUpload(
        agenda.v1.Agenda.CreateUploadRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUploadMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ConfirmUpload checks the object is in storage and makes the file part of the record. Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.ConfirmUploadResponse> confirmUpload(
        agenda.v1.Agenda.ConfirmUploadRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getConfirmUploadMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteFile removes a file of a record (and its object). Permission: agenda:event:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.DeleteFileResponse> deleteFile(
        agenda.v1.Agenda.DeleteFileRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteFileMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetFileUrl returns a short lived URL to download a file. Permission: agenda:event:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<agenda.v1.Agenda.GetFileUrlResponse> getFileUrl(
        agenda.v1.Agenda.GetFileUrlRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetFileUrlMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_EVENTS = 0;
  private static final int METHODID_GET_EVENT = 1;
  private static final int METHODID_LIST_UPCOMING = 2;
  private static final int METHODID_CREATE_EVENT = 3;
  private static final int METHODID_UPDATE_EVENT = 4;
  private static final int METHODID_DELETE_EVENT = 5;
  private static final int METHODID_PUT_EXCEPTION = 6;
  private static final int METHODID_DELETE_EXCEPTION = 7;
  private static final int METHODID_SET_MUTE = 8;
  private static final int METHODID_SET_MY_REMINDERS = 9;
  private static final int METHODID_LIST_CATEGORIES = 10;
  private static final int METHODID_PUT_CATEGORY = 11;
  private static final int METHODID_DELETE_CATEGORY = 12;
  private static final int METHODID_GET_SETTINGS = 13;
  private static final int METHODID_PUT_SETTINGS = 14;
  private static final int METHODID_EXPORT_ICS = 15;
  private static final int METHODID_LIST_RECORDS = 16;
  private static final int METHODID_GET_RECORD = 17;
  private static final int METHODID_PUT_RECORD = 18;
  private static final int METHODID_DELETE_RECORD = 19;
  private static final int METHODID_ADD_LOG = 20;
  private static final int METHODID_DELETE_LOG = 21;
  private static final int METHODID_MARK_DONE = 22;
  private static final int METHODID_CREATE_UPLOAD = 23;
  private static final int METHODID_CONFIRM_UPLOAD = 24;
  private static final int METHODID_DELETE_FILE = 25;
  private static final int METHODID_GET_FILE_URL = 26;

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
        case METHODID_LIST_EVENTS:
          serviceImpl.listEvents((agenda.v1.Agenda.ListEventsRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.ListEventsResponse>) responseObserver);
          break;
        case METHODID_GET_EVENT:
          serviceImpl.getEvent((agenda.v1.Agenda.GetEventRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.GetEventResponse>) responseObserver);
          break;
        case METHODID_LIST_UPCOMING:
          serviceImpl.listUpcoming((agenda.v1.Agenda.ListUpcomingRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.ListUpcomingResponse>) responseObserver);
          break;
        case METHODID_CREATE_EVENT:
          serviceImpl.createEvent((agenda.v1.Agenda.CreateEventRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.CreateEventResponse>) responseObserver);
          break;
        case METHODID_UPDATE_EVENT:
          serviceImpl.updateEvent((agenda.v1.Agenda.UpdateEventRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.UpdateEventResponse>) responseObserver);
          break;
        case METHODID_DELETE_EVENT:
          serviceImpl.deleteEvent((agenda.v1.Agenda.DeleteEventRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteEventResponse>) responseObserver);
          break;
        case METHODID_PUT_EXCEPTION:
          serviceImpl.putException((agenda.v1.Agenda.PutExceptionRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.PutExceptionResponse>) responseObserver);
          break;
        case METHODID_DELETE_EXCEPTION:
          serviceImpl.deleteException((agenda.v1.Agenda.DeleteExceptionRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteExceptionResponse>) responseObserver);
          break;
        case METHODID_SET_MUTE:
          serviceImpl.setMute((agenda.v1.Agenda.SetMuteRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.SetMuteResponse>) responseObserver);
          break;
        case METHODID_SET_MY_REMINDERS:
          serviceImpl.setMyReminders((agenda.v1.Agenda.SetMyRemindersRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.SetMyRemindersResponse>) responseObserver);
          break;
        case METHODID_LIST_CATEGORIES:
          serviceImpl.listCategories((agenda.v1.Agenda.ListCategoriesRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.ListCategoriesResponse>) responseObserver);
          break;
        case METHODID_PUT_CATEGORY:
          serviceImpl.putCategory((agenda.v1.Agenda.PutCategoryRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.PutCategoryResponse>) responseObserver);
          break;
        case METHODID_DELETE_CATEGORY:
          serviceImpl.deleteCategory((agenda.v1.Agenda.DeleteCategoryRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteCategoryResponse>) responseObserver);
          break;
        case METHODID_GET_SETTINGS:
          serviceImpl.getSettings((agenda.v1.Agenda.GetSettingsRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.GetSettingsResponse>) responseObserver);
          break;
        case METHODID_PUT_SETTINGS:
          serviceImpl.putSettings((agenda.v1.Agenda.PutSettingsRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.PutSettingsResponse>) responseObserver);
          break;
        case METHODID_EXPORT_ICS:
          serviceImpl.exportIcs((agenda.v1.Agenda.ExportIcsRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.ExportIcsResponse>) responseObserver);
          break;
        case METHODID_LIST_RECORDS:
          serviceImpl.listRecords((agenda.v1.Agenda.ListRecordsRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.ListRecordsResponse>) responseObserver);
          break;
        case METHODID_GET_RECORD:
          serviceImpl.getRecord((agenda.v1.Agenda.GetRecordRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.GetRecordResponse>) responseObserver);
          break;
        case METHODID_PUT_RECORD:
          serviceImpl.putRecord((agenda.v1.Agenda.PutRecordRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.PutRecordResponse>) responseObserver);
          break;
        case METHODID_DELETE_RECORD:
          serviceImpl.deleteRecord((agenda.v1.Agenda.DeleteRecordRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteRecordResponse>) responseObserver);
          break;
        case METHODID_ADD_LOG:
          serviceImpl.addLog((agenda.v1.Agenda.AddLogRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.AddLogResponse>) responseObserver);
          break;
        case METHODID_DELETE_LOG:
          serviceImpl.deleteLog((agenda.v1.Agenda.DeleteLogRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteLogResponse>) responseObserver);
          break;
        case METHODID_MARK_DONE:
          serviceImpl.markDone((agenda.v1.Agenda.MarkDoneRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.MarkDoneResponse>) responseObserver);
          break;
        case METHODID_CREATE_UPLOAD:
          serviceImpl.createUpload((agenda.v1.Agenda.CreateUploadRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.CreateUploadResponse>) responseObserver);
          break;
        case METHODID_CONFIRM_UPLOAD:
          serviceImpl.confirmUpload((agenda.v1.Agenda.ConfirmUploadRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.ConfirmUploadResponse>) responseObserver);
          break;
        case METHODID_DELETE_FILE:
          serviceImpl.deleteFile((agenda.v1.Agenda.DeleteFileRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.DeleteFileResponse>) responseObserver);
          break;
        case METHODID_GET_FILE_URL:
          serviceImpl.getFileUrl((agenda.v1.Agenda.GetFileUrlRequest) request,
              (io.grpc.stub.StreamObserver<agenda.v1.Agenda.GetFileUrlResponse>) responseObserver);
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
          getListEventsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.ListEventsRequest,
              agenda.v1.Agenda.ListEventsResponse>(
                service, METHODID_LIST_EVENTS)))
        .addMethod(
          getGetEventMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.GetEventRequest,
              agenda.v1.Agenda.GetEventResponse>(
                service, METHODID_GET_EVENT)))
        .addMethod(
          getListUpcomingMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.ListUpcomingRequest,
              agenda.v1.Agenda.ListUpcomingResponse>(
                service, METHODID_LIST_UPCOMING)))
        .addMethod(
          getCreateEventMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.CreateEventRequest,
              agenda.v1.Agenda.CreateEventResponse>(
                service, METHODID_CREATE_EVENT)))
        .addMethod(
          getUpdateEventMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.UpdateEventRequest,
              agenda.v1.Agenda.UpdateEventResponse>(
                service, METHODID_UPDATE_EVENT)))
        .addMethod(
          getDeleteEventMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.DeleteEventRequest,
              agenda.v1.Agenda.DeleteEventResponse>(
                service, METHODID_DELETE_EVENT)))
        .addMethod(
          getPutExceptionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.PutExceptionRequest,
              agenda.v1.Agenda.PutExceptionResponse>(
                service, METHODID_PUT_EXCEPTION)))
        .addMethod(
          getDeleteExceptionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.DeleteExceptionRequest,
              agenda.v1.Agenda.DeleteExceptionResponse>(
                service, METHODID_DELETE_EXCEPTION)))
        .addMethod(
          getSetMuteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.SetMuteRequest,
              agenda.v1.Agenda.SetMuteResponse>(
                service, METHODID_SET_MUTE)))
        .addMethod(
          getSetMyRemindersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.SetMyRemindersRequest,
              agenda.v1.Agenda.SetMyRemindersResponse>(
                service, METHODID_SET_MY_REMINDERS)))
        .addMethod(
          getListCategoriesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.ListCategoriesRequest,
              agenda.v1.Agenda.ListCategoriesResponse>(
                service, METHODID_LIST_CATEGORIES)))
        .addMethod(
          getPutCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.PutCategoryRequest,
              agenda.v1.Agenda.PutCategoryResponse>(
                service, METHODID_PUT_CATEGORY)))
        .addMethod(
          getDeleteCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.DeleteCategoryRequest,
              agenda.v1.Agenda.DeleteCategoryResponse>(
                service, METHODID_DELETE_CATEGORY)))
        .addMethod(
          getGetSettingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.GetSettingsRequest,
              agenda.v1.Agenda.GetSettingsResponse>(
                service, METHODID_GET_SETTINGS)))
        .addMethod(
          getPutSettingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.PutSettingsRequest,
              agenda.v1.Agenda.PutSettingsResponse>(
                service, METHODID_PUT_SETTINGS)))
        .addMethod(
          getExportIcsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.ExportIcsRequest,
              agenda.v1.Agenda.ExportIcsResponse>(
                service, METHODID_EXPORT_ICS)))
        .addMethod(
          getListRecordsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.ListRecordsRequest,
              agenda.v1.Agenda.ListRecordsResponse>(
                service, METHODID_LIST_RECORDS)))
        .addMethod(
          getGetRecordMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.GetRecordRequest,
              agenda.v1.Agenda.GetRecordResponse>(
                service, METHODID_GET_RECORD)))
        .addMethod(
          getPutRecordMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.PutRecordRequest,
              agenda.v1.Agenda.PutRecordResponse>(
                service, METHODID_PUT_RECORD)))
        .addMethod(
          getDeleteRecordMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.DeleteRecordRequest,
              agenda.v1.Agenda.DeleteRecordResponse>(
                service, METHODID_DELETE_RECORD)))
        .addMethod(
          getAddLogMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.AddLogRequest,
              agenda.v1.Agenda.AddLogResponse>(
                service, METHODID_ADD_LOG)))
        .addMethod(
          getDeleteLogMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.DeleteLogRequest,
              agenda.v1.Agenda.DeleteLogResponse>(
                service, METHODID_DELETE_LOG)))
        .addMethod(
          getMarkDoneMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.MarkDoneRequest,
              agenda.v1.Agenda.MarkDoneResponse>(
                service, METHODID_MARK_DONE)))
        .addMethod(
          getCreateUploadMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.CreateUploadRequest,
              agenda.v1.Agenda.CreateUploadResponse>(
                service, METHODID_CREATE_UPLOAD)))
        .addMethod(
          getConfirmUploadMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.ConfirmUploadRequest,
              agenda.v1.Agenda.ConfirmUploadResponse>(
                service, METHODID_CONFIRM_UPLOAD)))
        .addMethod(
          getDeleteFileMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.DeleteFileRequest,
              agenda.v1.Agenda.DeleteFileResponse>(
                service, METHODID_DELETE_FILE)))
        .addMethod(
          getGetFileUrlMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              agenda.v1.Agenda.GetFileUrlRequest,
              agenda.v1.Agenda.GetFileUrlResponse>(
                service, METHODID_GET_FILE_URL)))
        .build();
  }

  private static abstract class AgendaServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AgendaServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return agenda.v1.Agenda.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AgendaService");
    }
  }

  private static final class AgendaServiceFileDescriptorSupplier
      extends AgendaServiceBaseDescriptorSupplier {
    AgendaServiceFileDescriptorSupplier() {}
  }

  private static final class AgendaServiceMethodDescriptorSupplier
      extends AgendaServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    AgendaServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (AgendaServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AgendaServiceFileDescriptorSupplier())
              .addMethod(getListEventsMethod())
              .addMethod(getGetEventMethod())
              .addMethod(getListUpcomingMethod())
              .addMethod(getCreateEventMethod())
              .addMethod(getUpdateEventMethod())
              .addMethod(getDeleteEventMethod())
              .addMethod(getPutExceptionMethod())
              .addMethod(getDeleteExceptionMethod())
              .addMethod(getSetMuteMethod())
              .addMethod(getSetMyRemindersMethod())
              .addMethod(getListCategoriesMethod())
              .addMethod(getPutCategoryMethod())
              .addMethod(getDeleteCategoryMethod())
              .addMethod(getGetSettingsMethod())
              .addMethod(getPutSettingsMethod())
              .addMethod(getExportIcsMethod())
              .addMethod(getListRecordsMethod())
              .addMethod(getGetRecordMethod())
              .addMethod(getPutRecordMethod())
              .addMethod(getDeleteRecordMethod())
              .addMethod(getAddLogMethod())
              .addMethod(getDeleteLogMethod())
              .addMethod(getMarkDoneMethod())
              .addMethod(getCreateUploadMethod())
              .addMethod(getConfirmUploadMethod())
              .addMethod(getDeleteFileMethod())
              .addMethod(getGetFileUrlMethod())
              .build();
        }
      }
    }
    return result;
  }
}
