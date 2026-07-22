import java.io.IOException;

import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class UberMapper extends Mapper<Object, Text, Text, Text>
{

    public void map(Object key, Text value, Context context)
            throws IOException, InterruptedException
    {

        // Convert line into String
        String line = value.toString();

        // Skip header
        if(line.startsWith("Dispatching_base_number"))
            return;

        // Split line
        String[] fields = line.split(",");

        if(fields.length == 4)
        {

            String base = fields[0];

            String date = fields[1];

            String trips = fields[3];

            // Output
            // Key   = Base Number
            // Value = Date,Trips

            context.write(new Text(base),
                    new Text(date + "," + trips));

        }

    }

}