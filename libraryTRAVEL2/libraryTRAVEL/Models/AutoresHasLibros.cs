using System;
using System.Collections.Generic;

namespace libraryTRAVEL.Models;

public partial class AutoresHasLibros
{
    public int? AutoresId { get; set; }

    public int? LibrosId { get; set; }

    public virtual Autores? Autores { get; set; }

    public virtual Libros? Libros { get; set; }
}
