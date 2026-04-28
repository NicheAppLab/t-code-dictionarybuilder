package io.github.nicheapplab.tcodedictbuilder

import scala.io.Source
import scala.util.Using
import scala.collection.immutable.HashMap
import java.util.zip.{ZipEntry, ZipOutputStream}
import java.io._

import upickle.default.*


/** Provides the map of Qwerty two-keys-stroke to Japanese character */
object DictionaryBuilder {
  private val dictionary: Array[Array[Char]] = Using.resource(Source.fromResource("tcode_tbl.txt")){ source =>
    source.getLines()
      .map(_.toArray)
      .toArray
  }

  private val c_dictionary: Map[(Char, Char), Char] = Using.resource(Source.fromResource("bushu.rev")){ source =>
    source.getLines().map{ line =>
      line.size match
      case 2 => ((line.charAt(1), ' ') -> line.charAt(0))
      case 3 => ((line.charAt(1), line.charAt(2)) -> line.charAt(0))
      case _ => ((' ',' ') -> ' ')
    }.to(Map)
  }
  private val m_dictionary: Map[String, Array[String]] = Using.resource(Source.fromResource("mazegaki.dic")){ source =>
    source.getLines().map { line =>
      line.split('/').map(_.trim).toList match {
        case hd::tl => (hd -> tl.toArray)
       case Nil => ("" -> Array[String]())
      }
   }.to(Map)
  }
  def get(first: Int, second: Int):Char = dictionary(second)(first)
  def main(args: Array[String]): Unit = Using.Manager { use =>

    val fos = use(new FileOutputStream("tcode_dict.zip"))
    val zos = use(new ZipOutputStream(fos))

    zos.putNextEntry(new ZipEntry("tcode_tbl.msgpack"))
    upickle.default.writeBinaryTo(dictionary,zos)
    zos.closeEntry()

    zos.putNextEntry(new ZipEntry("bushu.msgpack"))
    upickle.default.writeBinaryTo(c_dictionary, zos)
    zos.closeEntry()

    zos.putNextEntry(new ZipEntry("mazegaki.msgpack"))
    upickle.default.writeBinaryTo(m_dictionary, zos)
    zos.closeEntry()
  }.get
}
