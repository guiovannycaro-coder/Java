using System;
using System.Collections.Generic;

namespace libraryTRAVEL.Models;

public partial class Editoriales
{
    public int Id { get; set; }

    public string? Nombre { get; set; }

    public string? Sede { get; set; }

    public virtual ICollection<Libros> Libros { get; } = new List<Libros>();
}
