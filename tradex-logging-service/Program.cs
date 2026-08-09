using tradex_logging_service.Models;
using Serilog;

Log.Logger = new LoggerConfiguration()
    .WriteTo.Console()
    .WriteTo.File(
        "logs/log-.txt",
        rollingInterval: RollingInterval.Day,
        retainedFileCountLimit: 30)
    .CreateLogger();

try
{
    Log.Information("TradeX Logging Service Starting...");

    var builder = WebApplication.CreateBuilder(args);

    builder.Host.UseSerilog();

    var app = builder.Build();

    app.MapGet("/", () =>
    {
        Log.Information("Logger Service API Called");
        return "TradeX Logger Service is Running";
    });
 
    app.MapPost("/api/log", (LogRequest request) =>
{
    switch (request.Level.ToUpper())
    {
        case "INFO":
            Log.Information("[{Service}] {Message}", request.Service, request.Message);
            break;

        case "WARNING":
            Log.Warning("[{Service}] {Message}", request.Service, request.Message);
            break;

        case "ERROR":
            Log.Error("[{Service}] {Message}", request.Service, request.Message);
            break;

        default:
            Log.Information("[{Service}] {Message}", request.Service, request.Message);
            break;
    }

    return Results.Ok(new
    {
        status = "Success",
        message = "Log saved successfully"
    });
});
    app.Run();
}
catch (Exception ex)
{
    Log.Fatal(ex, "Application failed to start");
}
finally
{
    Log.CloseAndFlush();
}