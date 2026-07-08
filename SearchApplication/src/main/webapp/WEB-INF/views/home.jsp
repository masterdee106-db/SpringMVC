<head>
    <meta charset="ISO-8859-1">
    <title>Home Page</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body>

<div class="container">
    <div class="card bg-dark text-white mx-auto mt-5" style="width:50%;">
        <div class="card-body py-5">

            <h3 class="text-center text-uppercase">
                MVC Search Application
            </h3>

            <form action="/SearchApplication/search" method="get">

                <div class="mb-3">
                    <input type="text"
                           class="form-control"
                           name="querybox"
                           placeholder="Enter your Keyword">
                </div>

                <div class="text-center">
                    <button class="btn btn-warning" type="submit">
                        Search
                    </button>
                </div>

            </form>

        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>

</body>